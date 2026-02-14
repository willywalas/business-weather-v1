package com.ms.business.weather.v1.service;

import com.ms.business.weather.v1.dto.response.WeatherCityResponse;

public interface WeatherService {
    WeatherCityResponse getWeatherCityByName(String name);
}
