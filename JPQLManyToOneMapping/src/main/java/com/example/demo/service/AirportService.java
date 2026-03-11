package com.example.demo.service;

import com.example.demo.model.Airport;

public interface AirportService {
    Airport saveAirport(Airport airport);
    Airport getAirport(Long id);
}
