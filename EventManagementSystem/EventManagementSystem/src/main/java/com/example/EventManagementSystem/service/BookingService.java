package com.example.EventManagementSystem.service;

import com.example.EventManagementSystem.entity.Booking;
import com.example.EventManagementSystem.entity.Event;
import com.example.EventManagementSystem.entity.User;
import com.example.EventManagementSystem.repository.BookingRepository;
import com.example.EventManagementSystem.repository.EventRepository;
import com.example.EventManagementSystem.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, EventRepository eventRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }


    public String bookEvent(Long userId, Long eventId) {

        if (bookingRepository.existsByUserIdAndEventId(userId, eventId)) {
            return "You have already booked this event.";
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event Not Found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setEvent(event);
        booking.setBookingDate(LocalDateTime.now());

        bookingRepository.save(booking);

        return "Event Booked Successfully";
    }



//     View My Bookings
    public List<Booking> getMyBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }



    public String cancelBooking(Long bookingId) {

        bookingRepository.deleteById(bookingId);

        return "Booking Cancelled Successfully";
    }

    public List<Booking> getBookingsByEvent(Long eventId) {

        return bookingRepository.findByEventId(eventId);
    }

}
