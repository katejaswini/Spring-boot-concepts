package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.CrossOrigin;
@EnableDiscoveryClient
@SpringBootApplication
public class SpringBootDemo003Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDemo003Application.class, args);
		System.out.println("spring boot with MySql");
	}

}
