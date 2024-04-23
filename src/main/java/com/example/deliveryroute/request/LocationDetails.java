package com.example.deliveryroute.request;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class LocationDetails {
    private Long id;
    private double latitude;
    private double longitude;
}
