package com.example.deliveryroute.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "user_details")
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserTypeEnum entityType;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String passwordHash;
    private double latitude;
    private double longitude;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private Boolean isActive = true;
}
