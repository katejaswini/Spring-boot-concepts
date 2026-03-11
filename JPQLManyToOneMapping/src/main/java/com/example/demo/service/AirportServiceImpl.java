package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.Airport;
import com.example.demo.model.Client;
import com.example.demo.repository.AirportRepository;

@Service
public class AirportServiceImpl implements AirportService {

    private final AirportRepository repo;

    public AirportServiceImpl(AirportRepository repo) {
        this.repo = repo;
    }

    @Override
    public Airport saveAirport(Airport airport) {

        // VERY IMPORTANT for One-to-Many
        if (airport.getClients() != null) {
            for (Client client : airport.getClients()) {
                client.setAirport(airport);
            }
        }

        return repo.save(airport);
    }

    @Override
    public Airport getAirport(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
