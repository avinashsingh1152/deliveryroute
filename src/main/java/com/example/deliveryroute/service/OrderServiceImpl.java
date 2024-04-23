package com.example.deliveryroute.service;

import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.AddOrderDetails;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public Order addOrderDetails(AddOrderDetails request) {
        return new Order(1L,1L, 1L,1L, 1L, 1L);
    }
}
