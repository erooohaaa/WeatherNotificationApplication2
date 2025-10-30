package org.example.service.strategy;

import org.example.model.WeatherData;
import org.springframework.stereotype.Service;

@Service
public class ScheduledUpdateStrategy implements UpdateStrategy {

    @Override
    public WeatherData updateWeather() {
        return new WeatherData(23.0, 70.0, 1013.0);
    }
}