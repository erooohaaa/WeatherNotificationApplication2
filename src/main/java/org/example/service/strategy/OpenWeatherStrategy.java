package org.example.service.strategy;

import org.example.model.WeatherData;
import org.jsoup.Jsoup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OpenWeatherStrategy implements UpdateStrategy {
    private static final Logger logger = LoggerFactory.getLogger(OpenWeatherStrategy.class);
    private final String API_KEY = "80c7b3e309e0b636d52baf4e3ee3615f";
    private final String API_URL = "https://api.openweathermap.org/data/2.5/weather?q=Astana&appid=%s&units=metric&lang=ru";
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public WeatherData updateWeather() {
        try {
            String url = String.format(API_URL, API_KEY);
            logger.info(" Attempting to fetch from OpenWeatherMap: {}", url);

            String jsonResponse = Jsoup.connect(url)
                    .ignoreContentType(true)
                    .timeout(10000)
                    .execute()
                    .body();

            logger.info(" Raw API response: {}", jsonResponse);

            JsonNode root = objectMapper.readTree(jsonResponse);

            // Проверяем успешность запроса
            if (root.has("cod")) {
                int code = root.get("cod").asInt();
                if (code != 200) {
                    String errorMessage = root.has("message") ? root.get("message").asText() : "Unknown error";
                    logger.error(" OpenWeatherMap API error {}: {}", code, errorMessage);
                    throw new RuntimeException("API error " + code + ": " + errorMessage);
                }
            }

            // Извлекаем данные
            JsonNode main = root.path("main");
            double temperature = main.path("temp").asDouble();
            double humidity = main.path("humidity").asDouble();
            double pressure = main.path("pressure").asDouble();

            String city = root.path("name").asText();
            String country = root.path("sys").path("country").asText();

            logger.info(" SUCCESS - Location: {}, {}, Temp: {}°C, Humidity: {}%, Pressure: {}hPa",
                    city, country, temperature, humidity, pressure);

            return new WeatherData(temperature, humidity, pressure);

        } catch (Exception e) {
            logger.error(" OpenWeatherMap API failed: {}", e.getMessage());
            logger.warn(" Using fallback data due to API failure");
            return getFallbackData();
        }
    }

    private WeatherData getFallbackData() {
        // Возвращаем более реалистичные данные для Астаны в октябре
        return new WeatherData(6.0, 65.0, 1015.0);
    }
}