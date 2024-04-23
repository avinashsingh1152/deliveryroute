package com.example.deliveryroute.service;

import com.example.deliveryroute.dao.OrderRepo;
import com.example.deliveryroute.dto.RequestToEntity;
import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.AddOrderDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;

    private RequestToEntity entityMapper;

    public OrderServiceImpl() {
        this.entityMapper = new RequestToEntity();
    }

    @Override
    public Order addOrderDetails(AddOrderDetails request) {
        Order order = entityMapper.getOrderEntityFromRequest(request);
        order = orderRepo.save(order);
        return order;
    }
}
