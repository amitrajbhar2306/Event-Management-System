package com.example.EventManagementSystem.controller;

import com.example.EventManagementSystem.dto.LoginRequest;
import com.example.EventManagementSystem.dto.LoginResponse;
import com.example.EventManagementSystem.dto.RegisterRequest;
import com.example.EventManagementSystem.entity.User;
import com.example.EventManagementSystem.repository.UserRepository;
import com.example.EventManagementSystem.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private  UserRepository repo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;



    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {

        if (!req.getPassword().equals(req.getConfirmPassword())) {
            return ResponseEntity.badRequest().body("Passwords do not match");
        }

        if (repo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

//        if (repo.findByEmail(req.getEmail()).isPresent()) {
//            return ResponseEntity.badRequest().body("Email already exists");
//        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));


        user.setRole("ROLE_USER");

        repo.save(user);

        return ResponseEntity.ok("User registered successfully");
    }

//
//    @PostMapping("/create-admin")
//    public ResponseEntity<String> createAdmin() {
//
//        if (repo.findByUsername("admin").isPresent()) {
//            return ResponseEntity.badRequest().body("Admin already exists");
//        }
//
//        User admin = new User();
//
//        admin.setUsername("admin");
//        admin.setEmail("admin@gmail.com");
//        admin.setPassword(encoder.encode("admin123"));
//        admin.setRole("ROLE_ADMIN");
//
//        repo.save(admin);
//
//        return ResponseEntity.ok("Admin Created Successfully");
//    }

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
//
//        try {
//
//            authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(
//                            request.getUsername(),
//                            request.getPassword()
//                    )
//            );
//
//            User user = repo.findByUsername(request.getUsername())
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//            String token = jwtService.generateToken(user.getUsername());

//            Map<String, Object> response = new HashMap<>();
//
//            response.put("token", token);
//            response.put("id", user.getId());
//            response.put("username", user.getUsername());
//            response.put("role", user.getRole());

//            return ResponseEntity.ok(response);


//
//        } catch (BadCredentialsException e) {
//
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                    .body("Invalid Username or Password");
//        }
//    }




//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
//
//        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
//                        request.getUsername(),
//                        request.getPassword()
//                )
//        );
//
//                    User user = repo.findByUsername(request.getUsername())
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//        String token = jwtService.generateToken(user.getUsername());
//
//        return ResponseEntity.ok(token);
//    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = repo.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername());

        LoginResponse response = new LoginResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}


