package org.example.model;

public enum StrategyType {
    REAL_TIME,
    SCHEDULED,
    MANUAL,
    ASTANA_GM,      // Gismeteo (парсинг)
    OPEN_WEATHER    // Новый - реальные данные через API
}