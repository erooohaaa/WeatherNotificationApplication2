package org.example.service.observer;

import org.example.model.WeatherData;
import org.example.repository.WeatherRepository;
import org.springframework.stereotype.Service;

@Service
public class DatabaseObserver implements Observer {

    private final WeatherRepository weatherRepository;

    public DatabaseObserver(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    @Override
    public void update(WeatherData data) {
        weatherRepository.save(data);
    }
}