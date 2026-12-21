package org.csystem.app.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class FirstApplicationRunnerSecond implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args)
    {
        System.out.println("First Application Runner-second started");
    }
}
