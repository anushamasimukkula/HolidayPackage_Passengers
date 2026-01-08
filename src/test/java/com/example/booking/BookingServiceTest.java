package com.example.booking;

import com.example.booking.entity.Booking;
import com.example.booking.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookingServiceTest {

    @Autowired
    private BookingService service;

    @Test
    void testAddPassengers() {
        Booking booking = new Booking();
        booking.setAdults(2);
        booking.setChildren(1);
        booking.setInfants(1);

        Booking saved = service.addPassengers(booking);
        assertNotNull(saved.getId());
    }
}
