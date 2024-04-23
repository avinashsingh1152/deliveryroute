package com.example.deliveryroute.service;

import org.springframework.stereotype.Service;

@Service
public class DistanceService {
    public double calculateTravelTime(double distance) {
        double speed = 20.0; // km per hour
        return distance / speed * 60; // Return time in minutes
    }
}