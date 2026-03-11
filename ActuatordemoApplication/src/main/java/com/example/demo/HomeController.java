package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "Welcome to Spring Boot Actuator Demo";
    }
}
//just to check with the montior of spring boot we use actuators //http://localhost:8080/actuator/health
// or http://localhost:8080/actuator/metrics
