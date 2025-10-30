package org.example.service.observer;

import org.example.model.WeatherData;
import org.example.model.WeatherUpdateMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class WebSocketObserver implements Observer {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketObserver(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void update(WeatherData data) {
        WeatherUpdateMessage message = new WeatherUpdateMessage(
                data.getTemperature(),
                data.getHumidity(),
                data.getPressure(),
                LocalDateTime.now()
        );

        messagingTemplate.convertAndSend("/topic/weather-updates", message);
    }
}