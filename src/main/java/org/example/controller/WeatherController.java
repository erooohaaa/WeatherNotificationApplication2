package org.example.controller;

import org.example.model.StrategyType;
import org.example.model.WeatherData;
import org.example.service.WeatherStationService;
import org.example.service.strategy.ManualUpdateStrategy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin("*")
public class WeatherController {

    private final WeatherStationService weatherStationService;
    private final ManualUpdateStrategy manualUpdateStrategy;

    public WeatherController(WeatherStationService weatherStationService, ManualUpdateStrategy manualUpdateStrategy) {
        this.weatherStationService = weatherStationService;
        this.manualUpdateStrategy = manualUpdateStrategy;
    }

    @PostMapping("/update")
    public CompletableFuture<WeatherData> updateWeather() {
        return weatherStationService.performUpdate();
    }

    @PostMapping("/strategy/{strategyType}")
    public ResponseEntity<String> switchStrategy(@PathVariable StrategyType strategyType) {
        weatherStationService.switchStrategy(strategyType);
        return ResponseEntity.ok("Strategy switched to: " + strategyType);
    }

    @PostMapping("/manual")
    public ResponseEntity<String> setManualData(@RequestParam Double temperature,
                                                @RequestParam Double humidity,
                                                @RequestParam Double pressure) {
        manualUpdateStrategy.setManualData(temperature, humidity, pressure);
        return ResponseEntity.ok("Manual data set successfully");
    }

    @GetMapping("/current")
    public ResponseEntity<WeatherData> getCurrentWeather() {
        WeatherData currentData = weatherStationService.getLastWeatherData();
        return ResponseEntity.ok(currentData);
    }
}