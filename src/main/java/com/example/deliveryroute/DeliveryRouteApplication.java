package com.example.deliveryroute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DeliveryRouteApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeliveryRouteApplication.class, args);
    }

}
