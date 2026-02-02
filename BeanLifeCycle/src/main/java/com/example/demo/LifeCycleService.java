package com.example.demo;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class LifeCycleService {

    // 1) Constructor -> called when bean is created
    public LifeCycleService() {
        System.out.println("1️⃣ Constructor: LifeCycleService bean created");
    }

    // 2) PostConstruct -> called after dependency injection
    @PostConstruct
    public void init() {
        System.out.println("3️⃣ @PostConstruct: Bean initialization logic executed");
    }

    // A normal business method
    public String getMessage() {
        return "✅ Bean is ready and being used!";
    }

    // 3) PreDestroy -> called when application is stopping
    @PreDestroy
    public void destroy() {
        System.out.println("5️⃣ @PreDestroy: Bean destruction logic executed");
    }
}
