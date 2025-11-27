package com.microservice.NotificatinoService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.microservice.NotificatinoService", "com.Microservice.CommonService"})
public class NotificatinoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificatinoServiceApplication.class, args);
	}

}
