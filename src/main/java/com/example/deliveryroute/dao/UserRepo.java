package com.example.deliveryroute.dao;


import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}
