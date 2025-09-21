package com.sportevent.webapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.sportevent.webapp")
public class WebappApplication {

	@Autowired
	private CustomProperties customProperties;

	public static void main(String[] args) {
		SpringApplication.run(WebappApplication.class, args);
	}
}
