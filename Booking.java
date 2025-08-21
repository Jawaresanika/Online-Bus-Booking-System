package com.example.busbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private User user;
    @ManyToOne private Bus bus;
    private LocalDateTime bookingTime = LocalDateTime.now();
    // Getters and Setters
}
