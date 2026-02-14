package com.ms.business.weather.v1.caller;

import com.ms.business.weather.v1.model.OpenWeatherMapResponseApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.function.Function;

@Component
public class OpenWeatherMapCaller {
    private static final Logger logger = LoggerFactory.getLogger(OpenWeatherMapCaller.class);

    private final RestTemplate restTemplate;
    private final String urlTemplate;

    public OpenWeatherMapCaller(RestTemplate restTemplate,
                                @Value("${api.openweathermap.url}") String urlTemplate) {
        this.restTemplate = restTemplate;
        this.urlTemplate = urlTemplate;
    }

    public Optional<OpenWeatherMapResponseApi> getCityWeatherOptional(String city) {
        logger.info("Starting request to OpenWeatherMap for city='{}'", city);
        Instant start = Instant.now();
        Function<String, ResponseEntity<OpenWeatherMapResponseApi>> requestFn =
                c -> restTemplate.getForEntity(urlTemplate, OpenWeatherMapResponseApi.class, c);

        Function<ResponseEntity<OpenWeatherMapResponseApi>, Optional<OpenWeatherMapResponseApi>> mapper =
                resp -> Optional.ofNullable(resp.getBody());
        return executeWithLogging(city, start, requestFn, mapper);
    }

    public OpenWeatherMapResponseApi getCityWeatherByNameCity(String city) {
        return getCityWeatherOptional(city).orElse(null);
    }

    private <T, R> Optional<R> executeWithLogging(
            String city,
            Instant start,
            Function<String, ResponseEntity<T>> requestFn,
            Function<ResponseEntity<T>, Optional<R>> mapper) {

        try {
            ResponseEntity<T> response = requestFn.apply(city);
            long durationMs = Duration.between(start, Instant.now()).toMillis();
            logger.info("OpenWeatherMap response for city='{}' -> status={}, duration={}ms",
                    city, response.getStatusCode(), durationMs);

            Optional<R> result = mapper.apply(response);
            result.ifPresentOrElse(
                    r -> { },
                    () -> logger.info("OpenWeatherMap returned empty body for city='{}'", city)
            );
            return result;
        } catch (RestClientException ex) {
            long durationMs = Duration.between(start, Instant.now()).toMillis();
            logger.error("Error calling OpenWeatherMap for city='{}' after {}ms", city, durationMs, ex);
            throw ex;
        }
    }
}
