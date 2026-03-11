package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpqlManyToOneMappingApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpqlManyToOneMappingApplication.class, args);
		System.out.println("JPQL Many to one mapping");
	}

}
