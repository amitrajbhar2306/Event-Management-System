package com.example.EventManagementSystem.controller;

import com.example.EventManagementSystem.entity.Event;
import com.example.EventManagementSystem.service.EventService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "http://localhost:5173/")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Event createEvent(@RequestBody Event event) {

        return service.createEvent(event);
    }


    @GetMapping
    public List<Event> getAllEvents() {
        return service.getAllEvents();
    }


    @GetMapping("/{id}")
    public Event getEvent(@PathVariable Long id) {
        return service.getEvent(id);
    }

    // Update Event
//    @PutMapping("/{id}")
//    public Event updateEvent(@PathVariable Long id,
//                             @RequestBody Event event) {
//
//        return service.updateEvent(id, event);
//    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteEvent(@PathVariable Long id) {

        return service.deleteEvent(id);
    }

}
