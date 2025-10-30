package org.example.controller;

import org.example.model.WeatherData;
import org.example.service.strategy.GismeteoAstanaStrategy;
import org.example.service.strategy.OpenWeatherStrategy;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private static final Logger logger = LoggerFactory.getLogger(TestController.class);
    private final OpenWeatherStrategy openWeatherStrategy;
    private final GismeteoAstanaStrategy gismeteoStrategy;

    public TestController(OpenWeatherStrategy openWeatherStrategy, GismeteoAstanaStrategy gismeteoStrategy) {
        this.openWeatherStrategy = openWeatherStrategy;
        this.gismeteoStrategy = gismeteoStrategy;
    }

    @GetMapping("/openweather")
    public ResponseEntity<String> testOpenWeather() {
        try {
            WeatherData data = openWeatherStrategy.updateWeather();
            return ResponseEntity.ok("OpenWeatherMap API работает отлично!\n\n" +
                    "Реальные данные Астаны:\n" +
                    "Температура: " + data.getTemperature() + "°C\n" +
                    "Влажность: " + data.getHumidity() + "%\n" +
                    "Давление: " + data.getPressure() + " hPa\n" +
                    "Время: " + data.getTimestamp());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("OpenWeatherMap API ошибка: " + e.getMessage());
        }
    }

    @GetMapping("/gismeteo")
    public ResponseEntity<String> testGismeteo() {
        try {
            WeatherData data = gismeteoStrategy.updateWeather();

            String result = "Gismeteo Test Result:\n\n" +
                    "Полученные данные:\n" +
                    "Температура: " + String.format("%.1f", data.getTemperature()) + "°C\n" +
                    "Влажность: " + String.format("%.1f", data.getHumidity()) + "%\n" +
                    "Давление: " + String.format("%.1f", data.getPressure()) + " hPa\n\n" +
                    "Статус: " + (checkGismeteoAccess() ? "Сайт доступен" : "Проблемы с доступом");

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Gismeteo Test Failed: " + e.getMessage());
        }
    }

    private boolean checkGismeteoAccess() {
        try {
            Document doc = Jsoup.connect("https://www.gismeteo.kz/weather-astana-5164/")
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(5000)
                    .get();

            return doc.title() != null && !doc.title().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}