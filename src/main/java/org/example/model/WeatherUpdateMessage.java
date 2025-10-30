package org.example.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class WeatherUpdateMessage {
    private final double temperature;
    private final double humidity;
    private final double pressure;
    private final LocalDateTime timestamp;
    private final String messageType = "WEATHER_UPDATE";

    public WeatherUpdateMessage(double temperature, double humidity, double pressure, LocalDateTime timestamp) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.timestamp = timestamp;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public double getPressure() {
        return pressure;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessageType() {
        return messageType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WeatherUpdateMessage that = (WeatherUpdateMessage) o;
        return Double.compare(temperature, that.temperature) == 0 && Double.compare(humidity, that.humidity) == 0 && Double.compare(pressure, that.pressure) == 0 && Objects.equals(timestamp, that.timestamp) && Objects.equals(messageType, that.messageType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(temperature, humidity, pressure, timestamp, messageType);
    }

    @Override
    public String toString() {
        return "WeatherUpdateMessage{" +
                "temperature=" + temperature +
                ", humidity=" + humidity +
                ", pressure=" + pressure +
                ", timestamp=" + timestamp +
                ", messageType='" + messageType + '\'' +
                '}';
    }
}