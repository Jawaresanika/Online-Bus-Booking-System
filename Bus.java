package com.example.busbooking.model;

import jakarta.persistence.*;

@Entity
public class Bus {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String route;
    private String busNumber;
    private String departureTime;
    // Getters and Setters
}
