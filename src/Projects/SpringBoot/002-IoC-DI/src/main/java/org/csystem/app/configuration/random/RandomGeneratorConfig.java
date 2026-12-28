package org.csystem.app.configuration.random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.Random;
import java.util.random.RandomGenerator;

@Configuration
public class RandomGeneratorConfig {
    @Bean("legacy")
    @Scope("prototype")
    public RandomGenerator randomGenerator()
    {
        return new Random();
    }
}
