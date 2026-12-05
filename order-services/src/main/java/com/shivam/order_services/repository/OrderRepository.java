package com.shivam.order_services.repository;

import com.shivam.order_services.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByUsername(String username);
}
