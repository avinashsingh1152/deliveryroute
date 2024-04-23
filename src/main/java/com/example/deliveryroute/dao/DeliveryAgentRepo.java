package com.example.deliveryroute.dao;


import com.example.deliveryroute.model.DeliveryAgent;
import com.example.deliveryroute.model.Order;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryAgentRepo extends JpaRepository<DeliveryAgent, Long> {

    @Query("SELECT da FROM DeliveryAgent da where da.available = true AND da.isActive = true order ") //
    public List<DeliveryAgent> findOnlineAvailableAgent(Pageable pageable);
}
