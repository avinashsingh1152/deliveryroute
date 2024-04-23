package com.example.deliveryroute.controller;

import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.AddOrderDetails;
import com.example.deliveryroute.service.OrderServiceImpl;
import com.example.deliveryroute.service.RouteOptimizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Map;

@RestController
public class DeliveryRouteController {
    @Autowired
    private RouteOptimizationService routeService;

    @Autowired
    private OrderServiceImpl orderService;

    @PostMapping("/conformOrder")
    public ResponseEntity<?> addOrderDetails(@RequestBody AddOrderDetails request) {
        try {
            boolean validate = request.isValid();
            if (validate) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(HttpStatus.BAD_REQUEST.toString());
            }
            Order orderDetails = orderService.addOrderDetails(request);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of("orderId", orderDetails.getId(), "message","Order Approved Successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(HttpStatus.INTERNAL_SERVER_ERROR.toString());
        }
    }
}
