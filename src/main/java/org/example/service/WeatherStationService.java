package org.example.service;

import org.example.model.StrategyType;
import org.example.model.WeatherData;
import org.example.service.observer.Observer;
import org.example.service.strategy.StrategyFactory;
import org.example.service.strategy.UpdateStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class WeatherStationService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherStationService.class);

    private final List<Observer> observers = new CopyOnWriteArrayList<>();
    private final StrategyFactory strategyFactory;
    private UpdateStrategy currentStrategy;
    private WeatherData lastWeatherData;
    private volatile boolean isUpdating = false; // Защита от дублирования

    public WeatherStationService(StrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
        this.currentStrategy = strategyFactory.createStrategy(StrategyType.REAL_TIME);
    }

    @Async
    public CompletableFuture<WeatherData> performUpdate() {
        // Защита от одновременных обновлений
        if (isUpdating) {
            logger.info("Update already in progress, skipping duplicate request");
            return CompletableFuture.completedFuture(lastWeatherData != null ? lastWeatherData : new WeatherData(20.0, 65.0, 1013.0));
        }

        isUpdating = true;
        try {
            logger.info("Performing weather update with strategy: {}", currentStrategy.getClass().getSimpleName());
            WeatherData data = currentStrategy.updateWeather();
            this.lastWeatherData = data;
            notifyObservers(data);
            logger.info(" Weather update completed successfully");
            return CompletableFuture.completedFuture(data);
        } catch (Exception e) {
            logger.error("Error during weather update: {}", e.getMessage());
            return CompletableFuture.completedFuture(lastWeatherData != null ? lastWeatherData : new WeatherData(20.0, 65.0, 1013.0));
        } finally {
            isUpdating = false;
        }
    }

    public void switchStrategy(StrategyType strategyType) {
        this.currentStrategy = strategyFactory.createStrategy(strategyType);
        logger.info("Strategy switched to: {}", strategyType);
    }

    private void notifyObservers(WeatherData data) {
        for (Observer observer : observers) {
            try {
                observer.update(data);
            } catch (Exception e) {
                logger.error(" Error notifying observer: {}", e.getMessage());
            }
        }
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public WeatherData getLastWeatherData() {
        return lastWeatherData != null ? lastWeatherData : new WeatherData(20.0, 65.0, 1013.0);
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        logger.info("WeatherStationService initialized with strategy: {}",
                currentStrategy.getClass().getSimpleName());
    }
}