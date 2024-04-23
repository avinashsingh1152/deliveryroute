package com.example.deliveryroute.dto;

import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.model.User;
import com.example.deliveryroute.request.AddOrderDetails;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class RequestToEntity {
    public Order getOrderEntityFromRequest(AddOrderDetails request, User user) {
        return Order.builder().customerId(request.getUserId())
                .restaurant(user)
                .preparationTime(request.getPreparationTime())
                .amount(request.getAmount())
                .createAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata"))).build();
    }
}
