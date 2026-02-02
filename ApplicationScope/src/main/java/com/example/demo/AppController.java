package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
private final AppBean appBean;
public AppController(AppBean appBean) {
	this.appBean=appBean;
}
@GetMapping("/App")
public String appScopeTest() {
	return "ApplicationId :"+appBean.getAppId()+"| Bean hashcode"+appBean.hashCode();
}
}
