package org.example.service.strategy;

import org.example.model.WeatherData;
import org.springframework.stereotype.Service;

@Service
public class ManualUpdateStrategy implements UpdateStrategy {

    private WeatherData lastManualData;

    @Override
    public WeatherData updateWeather() {
        if (lastManualData == null) {
            lastManualData = new WeatherData(20.0, 65.0, 1015.0);
        }
        return lastManualData;
    }

    public void setManualData(Double temperature, Double humidity, Double pressure) {
        this.lastManualData = new WeatherData(temperature, humidity, pressure);
    }
}