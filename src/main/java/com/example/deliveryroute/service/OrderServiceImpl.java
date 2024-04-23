package com.example.deliveryroute.service;

import com.example.deliveryroute.dao.OrderRepo;
import com.example.deliveryroute.dao.UserRepo;
import com.example.deliveryroute.dto.RequestToEntity;
import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.model.User;
import com.example.deliveryroute.request.AddOrderDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;

    private RequestToEntity entityMapper;
    private final UserRepo userRepo;

    public OrderServiceImpl(UserRepo userRepo) {
        this.entityMapper = new RequestToEntity();
        this.userRepo = userRepo;
    }

    @Override
    public Order addOrderDetails(AddOrderDetails request) {
        User user = userRepo.findById(request.getRestaurantId()).get();
        Order order = entityMapper.getOrderEntityFromRequest(request, user);
        order = orderRepo.save(order);
        return order;
    }
}
