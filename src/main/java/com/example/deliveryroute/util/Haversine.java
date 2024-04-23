package com.example.deliveryroute.util;

import com.example.deliveryroute.model.Location;
import com.example.deliveryroute.request.LocationDetails;

public class Haversine {
    private static final double EARTH_RADIUS = 6371.01; // Kilometers

    public static double calculateDistance(LocationDetails start, LocationDetails end) {

        double dLat = Math.toRadians(end.getLatitude() - start.getLatitude());
        double dLon = Math.toRadians(end.getLongitude() - start.getLongitude());
        double lat1 = Math.toRadians(start.getLatitude());
        double lat2 = Math.toRadians(end.getLatitude());

        double a = Math.pow(Math.sin(dLat / 2), 2) + Math.pow(Math.sin(dLon / 2), 2) * Math.cos(lat1) * Math.cos(lat2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }
}
