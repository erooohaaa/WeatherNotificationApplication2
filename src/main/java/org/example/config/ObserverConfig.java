package org.example.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObserverConfig {
    private static final Logger logger = LoggerFactory.getLogger(ObserverConfig.class);

    @PostConstruct
    public void initializeObservers() {
        logger.info("Observers successfully initialized!");
    }
}