package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EurekaClientProject1Application {

	public static void main(String[] args) {
		SpringApplication.run(EurekaClientProject1Application.class, args);
		System.out.println("Eureka Client 1 is running");
	}

}
