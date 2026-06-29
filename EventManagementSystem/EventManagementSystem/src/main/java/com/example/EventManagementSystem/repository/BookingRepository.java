package com.example.EventManagementSystem.repository;

import com.example.EventManagementSystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

//    List<Booking> findByUserId(Long userId);
//
//    List<Booking> findByEventId(Long eventId);

    List<Booking> findByUserId(Long userId);

    List<Booking> findByEventId(Long eventId);

    boolean existsByUserIdAndEventId(Long userId, Long eventId);



}
