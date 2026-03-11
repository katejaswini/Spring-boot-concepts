package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Airport;
import com.example.demo.service.AirportService;

@RestController
@RequestMapping("/airports")
public class AirportController {

    private final AirportService service;

    public AirportController(AirportService service) {
        this.service = service;
    }

    @PostMapping
    public Airport saveAirport(@RequestBody Airport airport) {
        return service.saveAirport(airport);
    }

    @GetMapping("/{id}")
    public Airport getAirport(@PathVariable Long id) {
        return service.getAirport(id);
    }
}

