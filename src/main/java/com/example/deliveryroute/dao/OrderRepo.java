package com.example.deliveryroute.dao;


import com.example.deliveryroute.model.Order;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o where o.deliveryAgentId is null")
    public List<Order> findUnAssignedAgentId(Pageable pageable);
}
