package com.ms.business.weather.v1.adapter;

import com.ms.business.weather.v1.dto.response.WeatherCityResponse;
import com.ms.business.weather.v1.model.OpenWeatherMapResponseApi;

import java.util.Optional;

public class WeatherAdapter {
    public static void buildWeatherCityResponse(OpenWeatherMapResponseApi openWeatherMapResponseApi, WeatherCityResponse weatherCityResponse) {
        Optional.ofNullable(weatherCityResponse).ifPresent(response ->
                Optional.ofNullable(openWeatherMapResponseApi).ifPresent(api -> {
                    response.setId(api.getId());
                    response.setName(api.getName());
                    Optional.ofNullable(api.getMain()).ifPresent(main -> {
                        response.setTemp(main.getTemp());
                        response.setFeels_like(main.getFeels_like());
                        response.setTemp_min(main.getTemp_min());
                        response.setTemp_max(main.getTemp_max());
                        response.setPressure(main.getPressure());
                        response.setHumidity(main.getHumidity());
                    });
                })
        );
    }
}
