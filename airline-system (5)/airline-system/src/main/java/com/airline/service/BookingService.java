package com.airline.service;

import com.airline.model.Booking;
import com.airline.model.Flight;
import com.airline.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightService flightService;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(String bookingId) {
        return bookingRepository.findById(bookingId);
    }

    @Transactional
    public Booking createBooking(String flightNumber, int seats, String passengerName, String passengerEmail) {
        Flight flight = flightService.getFlightById(flightNumber)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightNumber));

        if (seats <= 0) {
            throw new IllegalArgumentException("Seats must be at least 1");
        }
        if (seats > flight.getAvailableSeats()) {
            throw new IllegalArgumentException("Not enough seats available. Available: " + flight.getAvailableSeats());
        }

        // Deduct seats
        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
        flightService.save(flight);

        Booking booking = new Booking(flight, seats, passengerName, passengerEmail);
        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking cancelBooking(String bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new IllegalArgumentException("Booking is already cancelled");
        }

        // Restore seats
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + booking.getSeats());
        flightService.save(flight);

        booking.setStatus("CANCELLED");
        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking updateBooking(String bookingId, int newSeats) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new IllegalArgumentException("Cannot update a cancelled booking");
        }

        Flight flight = booking.getFlight();
        int diff = newSeats - booking.getSeats();

        if (diff > flight.getAvailableSeats()) {
            throw new IllegalArgumentException("Not enough seats available for update");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - diff);
        flightService.save(flight);

        booking.setSeats(newSeats);
        booking.setTotal(newSeats * flight.getPrice());
        return bookingRepository.save(booking);
    }
}
