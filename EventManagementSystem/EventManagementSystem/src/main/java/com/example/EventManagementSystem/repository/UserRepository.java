package com.example.EventManagementSystem.repository;

import com.example.EventManagementSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);


//    Optional<User> findByUsername(String username);
//
//    Optional<User> findByEmail(String email);
//
//    boolean existsByUsername(String username);
//
//    boolean existsByEmail(String email);
}
