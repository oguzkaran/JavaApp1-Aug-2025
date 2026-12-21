package org.csystem.app.component;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Sample {
    //...
    public Sample()
    {
        System.out.println("Sample created via default constructor");
    }

    @PostConstruct
    public void initialize()
    {
        System.out.println("Sample initialized");
    }

    public void foo()
    {
        System.out.println("Sample.foo invoked");
    }
}


