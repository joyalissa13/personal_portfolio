package com.portfolio.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	// Railway, Render, or Fly.io  for hosting server - it's cheap
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
