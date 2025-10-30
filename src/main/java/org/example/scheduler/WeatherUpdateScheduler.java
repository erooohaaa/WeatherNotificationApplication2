package org.example.scheduler;

import org.example.service.WeatherStationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherUpdateScheduler {

    private final WeatherStationService weatherStationService;

    public WeatherUpdateScheduler(WeatherStationService weatherStationService) {
        this.weatherStationService = weatherStationService;
    }

    @Scheduled(fixedRate = 30000)
    public void scheduledWeatherUpdate() {
        weatherStationService.performUpdate();
    }
}