package com.example.deliveryroute.service;

import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.AddOrderDetails;

public interface OrderService {
    public Order addOrderDetails(AddOrderDetails request);
}
