package org.example.service.observer;

import org.example.model.WeatherData;

public interface Observer {
    void update(WeatherData data);
}