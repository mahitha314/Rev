package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PrototypeDemoApplication {

	public static void main(String[] args) {
	ApplicationContext context=	SpringApplication.run(PrototypeDemoApplication.class, args);
	EmployeService obj1=context.getBean(EmployeService.class);
	EmployeService obj2=context.getBean(EmployeService.class);
	System.out.println(obj1.hashCode());
	System.out.println(obj2.hashCode());
	if(obj1==obj2) {
		System.out.println("same object");
	}else {
		System.out.println("Different object");
	}
	}

}
