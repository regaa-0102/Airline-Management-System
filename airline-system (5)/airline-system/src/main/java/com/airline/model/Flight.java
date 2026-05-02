package com.airline.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @Column(nullable = false, unique = true)
    private String flightNumber;

    @NotBlank(message = "Airline name is required")
    private String airlineName;

    @Min(value = 1, message = "Total seats must be at least 1")
    private int totalSeats;

    private int availableSeats;

    @Min(value = 0, message = "Price cannot be negative")
    private double price;

    private String origin;
    private String destination;
    private String departureTime;

    public Flight() {}

    public Flight(String flightNumber, String airlineName, int totalSeats, double price,
                  String origin, String destination, String departureTime) {
        this.flightNumber = flightNumber;
        this.airlineName = airlineName;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.price = price;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    // Getters & Setters
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
}
