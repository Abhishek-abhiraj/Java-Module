package com.CodingShuttle.Abhishek.Module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    static void pay(){
        System.out.println("Paying...");
    }

    @PostConstruct
    public void afterIntialised(){
        System.out.println("Before Paying....");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("After Paying...");
    }
}
