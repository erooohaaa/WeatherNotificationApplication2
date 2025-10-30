package org.example.service.strategy;

import org.example.model.WeatherData;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RealTimeUpdateStrategy implements UpdateStrategy {
    private final Random random = new Random();
    private double lastTemperature = 20.0;

    @Override
    public WeatherData updateWeather() {
        try {
            Thread.sleep(100);

            double tempChange = (random.nextDouble() - 0.5) * 4;
            lastTemperature = Math.max(-10, Math.min(40, lastTemperature + tempChange));

            return new WeatherData(
                    Math.round(lastTemperature * 10.0) / 10.0,
                    40 + random.nextDouble() * 50,
                    1000 + random.nextDouble() * 30
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new WeatherData(20.0, 65.0, 1013.0);
        }
    }
}