package com.example.EventManagementSystem.controller;

import com.example.EventManagementSystem.entity.Booking;
import com.example.EventManagementSystem.service.BookingService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173/")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }


    @PostMapping("/{userId}/{eventId}")
    @PreAuthorize("hasRole('USER')")
    public String bookEvent(@PathVariable Long userId,@PathVariable Long eventId) {

        return service.bookEvent(userId, eventId);
    }

//    @PostMapping("/{eventId}")
//    public String bookEvent(@PathVariable Long eventId) {
//
//        return service.bookEvent(eventId);
//
//    }

    @GetMapping("/user/{userId}")
    public List<Booking> myBookings(@PathVariable Long userId) {

        return service.getMyBookings(userId);
    }


    @DeleteMapping("/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {

        return service.cancelBooking(bookingId);
    }


    @GetMapping("/event/{eventId}")
    public List<Booking> eventBookings(@PathVariable Long eventId) {

        return service.getBookingsByEvent(eventId);
    }
}