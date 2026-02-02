package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
public class EmployeService {
public EmployeService() {
	System.out.println("Employee Service Constructor called");
}
public String getEmployeeInfo() {
	return "prototype bean";
}
}
