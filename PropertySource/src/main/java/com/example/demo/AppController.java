package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
private AppService appService;
public AppController(AppService appService ) {
	this.appService=appService;
}
@GetMapping("/info")
public String getInfo() {
	return appService.getAppInfo();
}
}
