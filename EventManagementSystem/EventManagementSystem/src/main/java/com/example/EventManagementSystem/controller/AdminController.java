package com.example.EventManagementSystem.controller;

import com.example.EventManagementSystem.entity.Event;
import com.example.EventManagementSystem.entity.User;
import com.example.EventManagementSystem.repository.EventRepository;
import com.example.EventManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EventRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    @PostMapping("/event")
    public Event createEvent(@RequestBody Event event){

        return repository.save(event);

    }

}
