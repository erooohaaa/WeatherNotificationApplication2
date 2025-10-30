package org.example.controller;

import org.example.service.WeatherStationService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import java.util.concurrent.atomic.AtomicLong;

@Controller
public class WebSocketController {
    private final WeatherStationService weatherStationService;
    private final AtomicLong lastUpdateTime = new AtomicLong(0);
    private static final long UPDATE_COOLDOWN_MS = 3000; // 3 секунды между обновлениями

    public WebSocketController(WeatherStationService weatherStationService) {
        this.weatherStationService = weatherStationService;
    }

    @MessageMapping("/request-update")
    public void requestUpdate() {
        long currentTime = System.currentTimeMillis();
        long lastTime = lastUpdateTime.get();

        // Проверяем, не было ли обновления слишком недавно
        if (currentTime - lastTime < UPDATE_COOLDOWN_MS) {
            System.out.println("Too many update requests, skipping...");
            return;
        }

        // Обновляем время последнего запроса
        if (lastUpdateTime.compareAndSet(lastTime, currentTime)) {
            weatherStationService.performUpdate();
        }
    }
}