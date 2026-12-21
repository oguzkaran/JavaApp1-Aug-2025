package org.csystem.app.configuration.executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class SingleThreadExecutorConfig {
    @Bean
    public ExecutorService singleThreadExecutor()
    {
        System.out.println("SingleThreadExecutor created");
        return Executors.newSingleThreadExecutor();
    }
}
