package com.mod1.citizenapp.infrastructure.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GraylogConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(GraylogConfig.class);

    @PostConstruct
    public void start() {
        LOGGER.info("Citizen application started.");
    }
}
