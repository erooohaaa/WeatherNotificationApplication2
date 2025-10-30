package org.example.service.strategy;

import org.example.model.StrategyType;
import org.springframework.stereotype.Component;


@Component
public class StrategyFactory {

    private final RealTimeUpdateStrategy realTimeStrategy;
    private final ScheduledUpdateStrategy scheduledStrategy;
    private final ManualUpdateStrategy manualStrategy;
    private final GismeteoAstanaStrategy gismeteoStrategy;
    private final OpenWeatherStrategy openWeatherStrategy; // Добавляем

    public StrategyFactory(RealTimeUpdateStrategy realTimeStrategy,
                           ScheduledUpdateStrategy scheduledStrategy,
                           ManualUpdateStrategy manualStrategy,
                           GismeteoAstanaStrategy gismeteoStrategy,
                           OpenWeatherStrategy openWeatherStrategy) { // Добавляем в конструктор
        this.realTimeStrategy = realTimeStrategy;
        this.scheduledStrategy = scheduledStrategy;
        this.manualStrategy = manualStrategy;
        this.gismeteoStrategy = gismeteoStrategy;
        this.openWeatherStrategy = openWeatherStrategy;
    }

    public UpdateStrategy createStrategy(StrategyType strategyType) {
        switch (strategyType) {
            case REAL_TIME:
                return realTimeStrategy;
            case SCHEDULED:
                return scheduledStrategy;
            case MANUAL:
                return manualStrategy;
            case ASTANA_GM:
                return gismeteoStrategy;
            case OPEN_WEATHER:          // Добавляем новый кейс
                return openWeatherStrategy;
            default:
                throw new IllegalArgumentException("Unknown strategy type: " + strategyType);
        }
    }
}