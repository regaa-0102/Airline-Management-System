package com.airline.service;

import com.airline.model.Flight;
import com.airline.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Optional<Flight> getFlightById(String flightNumber) {
        return flightRepository.findById(flightNumber);
    }

    public Flight addFlight(Flight flight) {
        if (flightRepository.existsById(flight.getFlightNumber())) {
            throw new IllegalArgumentException("Flight number already exists: " + flight.getFlightNumber());
        }
        flight.setAvailableSeats(flight.getTotalSeats());
        return flightRepository.save(flight);
    }

    public Flight updateFlight(String flightNumber, Flight updated) {
        Flight existing = flightRepository.findById(flightNumber)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightNumber));

        existing.setAirlineName(updated.getAirlineName());
        existing.setPrice(updated.getPrice());
        existing.setOrigin(updated.getOrigin());
        existing.setDestination(updated.getDestination());
        existing.setDepartureTime(updated.getDepartureTime());

        // Adjust available seats if totalSeats changed
        int diff = updated.getTotalSeats() - existing.getTotalSeats();
        existing.setTotalSeats(updated.getTotalSeats());
        existing.setAvailableSeats(Math.max(0, existing.getAvailableSeats() + diff));

        return flightRepository.save(existing);
    }

    public void deleteFlight(String flightNumber) {
        if (!flightRepository.existsById(flightNumber)) {
            throw new IllegalArgumentException("Flight not found: " + flightNumber);
        }
        flightRepository.deleteById(flightNumber);
    }

    public Flight save(Flight flight) {
        return flightRepository.save(flight);
    }
}
