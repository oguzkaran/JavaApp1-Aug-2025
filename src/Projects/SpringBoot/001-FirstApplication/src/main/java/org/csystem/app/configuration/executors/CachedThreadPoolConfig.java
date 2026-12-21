package org.csystem.app.configuration.executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class CachedThreadPoolConfig {
    @Bean
    public ExecutorService cachedThreadPool()
    {
        System.out.println("Cached thread pool created");
        return Executors.newCachedThreadPool();
    }
}
