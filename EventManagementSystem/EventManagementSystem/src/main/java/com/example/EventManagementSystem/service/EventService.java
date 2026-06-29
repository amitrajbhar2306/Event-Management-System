package com.example.EventManagementSystem.service;

import com.example.EventManagementSystem.entity.Event;
import com.example.EventManagementSystem.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }


    public Event createEvent(Event event) {
        return repository.save(event);
    }


    public List<Event> getAllEvents() {
        return repository.findAll();
    }


    public Event getEvent(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event Not Found"));
    }

    // Update Event
//    public Event updateEvent(Long id, Event event) {
//
//        Event existing = getEvent(id);
//
//        existing.setEventName(event.getEventName());
//        existing.setEventDate(event.getEventDate());
//        existing.setLocation(event.getLocation());
//        existing.setDescription(event.getDescription());
//
//        return repository.save(existing);
//    }
    public String deleteEvent(Long id) {

        repository.deleteById(id);

        return "Event Deleted Successfully";
    }

}
