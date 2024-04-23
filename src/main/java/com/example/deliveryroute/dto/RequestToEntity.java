package com.example.deliveryroute.dto;

import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.AddOrderDetails;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class RequestToEntity {
    public Order getOrderEntityFromRequest(AddOrderDetails request) {
        return Order.builder().customerId(request.getUserId())
                .restaurantId(request.getRestaurantId())
                .preparationTime(request.getPreparationTime())
                .amount(request.getAmount())
                .createAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata"))).build();
    }
}
