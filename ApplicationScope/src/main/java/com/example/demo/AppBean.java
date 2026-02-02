package com.example.demo;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.context.annotation.ApplicationScope;

@Component
@ApplicationScope
public class AppBean {
private final String appId;
public AppBean() {
	this.appId=UUID.randomUUID().toString();
}

public String getAppId() {
	return appId;
}
}
