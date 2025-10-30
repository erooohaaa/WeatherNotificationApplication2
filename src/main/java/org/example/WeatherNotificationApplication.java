package org.example;

import org.example.service.WeatherStationService;
import org.example.service.observer.DatabaseObserver;
import org.example.service.observer.WebSocketObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAsync
@EnableScheduling
public class WeatherNotificationApplication {
    private static final Logger logger = LoggerFactory.getLogger(WeatherNotificationApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(WeatherNotificationApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(WeatherStationService stationService, WebSocketObserver wsObserver, DatabaseObserver dbObserver) {
        return args -> {
            stationService.addObserver(wsObserver);
            stationService.addObserver(dbObserver);
            logger.info("Weather Station initialized with observers");
        };
    }
}