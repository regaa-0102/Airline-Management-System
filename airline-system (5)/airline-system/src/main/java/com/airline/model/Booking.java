package com.airline.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    private String bookingId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "flight_number")
    private Flight flight;

    private int seats;
    private double total;
    private String passengerName;
    private String passengerEmail;
    private String status; // CONFIRMED, CANCELLED

    @Column(name = "booked_at")
    private String bookedAt;

    public Booking() {}

    public Booking(Flight flight, int seats, String passengerName, String passengerEmail) {
        this.bookingId = "BK" + System.currentTimeMillis();
        this.flight = flight;
        this.seats = seats;
        this.total = seats * flight.getPrice();
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.status = "CONFIRMED";
        this.bookedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // Getters & Setters
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getPassengerEmail() { return passengerEmail; }
    public void setPassengerEmail(String passengerEmail) { this.passengerEmail = passengerEmail; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getBookedAt() { return bookedAt; }
    public void setBookedAt(String bookedAt) { this.bookedAt = bookedAt; }
}
