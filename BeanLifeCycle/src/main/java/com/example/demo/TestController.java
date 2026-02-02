package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final LifeCycleService lifeCycleService;

    // 2️⃣ Dependency Injection happens here
    public TestController(LifeCycleService lifeCycleService) {
        this.lifeCycleService = lifeCycleService;
        System.out.println("2️⃣ Constructor: TestController created & bean injected");
    }

    @GetMapping("/life")
    public String checkLifeCycle() {
        System.out.println("4️⃣ Controller Method: Bean is being used now");
        return lifeCycleService.getMessage();
    }
}
