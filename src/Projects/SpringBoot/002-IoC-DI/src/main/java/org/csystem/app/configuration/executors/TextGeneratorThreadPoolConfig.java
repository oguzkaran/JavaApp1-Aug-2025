package org.csystem.app.configuration.executors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class TextGeneratorThreadPoolConfig {
    @Bean
    public ExecutorService threadPool(@Value("${files.count:2}") int count)
    {
        return Executors.newFixedThreadPool(count * 2);
    }
}
