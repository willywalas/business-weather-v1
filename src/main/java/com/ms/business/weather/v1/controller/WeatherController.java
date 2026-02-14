package com.ms.business.weather.v1.controller;

import com.ms.business.weather.v1.dto.response.WeatherCityResponse;
import com.ms.business.weather.v1.model.Weather;
import com.ms.business.weather.v1.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/business/weather")
public class WeatherController {
    @Autowired
    WeatherService weatherService;

    @GetMapping("/city/{name}")
    public ResponseEntity<WeatherCityResponse> getWeatherCore (@PathVariable String name) {
        try {
            WeatherCityResponse weatherCityResponse = weatherService.getWeatherCityByName(name);
            if (weatherCityResponse == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            return ResponseEntity.ok(weatherCityResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
