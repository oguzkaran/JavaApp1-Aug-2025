package org.csystem.app.configuration.datetime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.time.LocalDateTime;

@Configuration
public class LocalDateTimeConfig {
    @Bean
    @Scope("prototype")
    public LocalDateTime localDateTime()
    {
        System.out.println("LocalDateTime created");
        return LocalDateTime.now();
    }
}
