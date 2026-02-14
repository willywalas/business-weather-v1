package com.ms.business.weather.v1.service.impl;

import com.ms.business.weather.v1.adapter.WeatherAdapter;
import com.ms.business.weather.v1.caller.OpenWeatherMapCaller;
import com.ms.business.weather.v1.dto.response.WeatherCityResponse;
import com.ms.business.weather.v1.model.OpenWeatherMapResponseApi;
import com.ms.business.weather.v1.service.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class WeatherServiceImpl implements WeatherService {

    @Autowired
    private OpenWeatherMapCaller openWeatherMapCaller;

    @Override
    public WeatherCityResponse getWeatherCityByName(String name) {
        return Optional.ofNullable(openWeatherMapCaller.getCityWeatherByNameCity(name))
                .map(api -> {
                    WeatherCityResponse resp = new WeatherCityResponse();
                    WeatherAdapter.buildWeatherCityResponse(api, resp);
                    return resp;
                })
                .orElseGet(WeatherCityResponse::new);
    }
}
