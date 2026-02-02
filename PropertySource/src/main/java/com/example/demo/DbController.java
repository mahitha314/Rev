package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DbController {
	private final DataConfig dbConfig;

	public DbController(DataConfig dataConfig) {
		this.dbConfig = dataConfig;
	}
	
	@GetMapping("/db")
	public String getDbnfo() {
		return dbConfig.getDbDetails();	
		}
}
