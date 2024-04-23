package com.example.deliveryroute.dao;


import com.example.deliveryroute.model.Location;
import com.example.deliveryroute.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationRepo extends JpaRepository<Location, Long> {
}
