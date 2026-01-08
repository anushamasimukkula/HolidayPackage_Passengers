package com.example.booking.service;

import com.example.booking.entity.Booking;
import com.example.booking.exception.InvalidPassengerException;
import com.example.booking.repository.BookingRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private static final Logger logger =
            LogManager.getLogger(BookingService.class);

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking addPassengers(Booking booking) {

        logger.info("Adding passengers to booking");

        if (booking.getAdults() <= 0) {
            throw new InvalidPassengerException("At least one adult is required");
        }

        if (booking.getChildren() < 0 || booking.getInfants() < 0) {
            throw new InvalidPassengerException("Invalid children or infant count");
        }

        return repository.save(booking);
    }
}
