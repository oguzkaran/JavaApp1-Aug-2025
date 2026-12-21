package org.csystem.app.component;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Mample {
    //...
    public Mample()
    {
        System.out.println("Mample created via default constructor");
    }

    @PostConstruct
    public void init()
    {
        System.out.println("Mample initialized");
    }

    public void foo()
    {
        System.out.println("Mample.foo invoked");
    }
}


