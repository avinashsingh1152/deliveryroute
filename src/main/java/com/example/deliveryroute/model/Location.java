package com.example.deliveryroute.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@Entity
@Table(name = "location_details")
@AllArgsConstructor
@NoArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    private String address1;
    private String address2;
    private String district;
    private String state;
    private String country;

    private double latitude;
    private double longitude;
    private LocalDateTime createAt;
    private LocalDateTime modifiedAt;
}