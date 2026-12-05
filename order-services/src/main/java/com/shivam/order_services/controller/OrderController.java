package com.shivam.order_services.controller;

import com.shivam.order_services.dao.OrderRequest;
import com.shivam.order_services.model.Order;
import com.shivam.order_services.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestHeader(value = "X-User-Id", defaultValue = "guest") String username, @RequestBody OrderRequest orderRequest) {
        Order saveOrder = orderService.placeOrder(username, orderRequest.skuCode(), orderRequest.quantity());
        return ResponseEntity.status(HttpStatus.CREATED).body(saveOrder);
    }

    @GetMapping
    public List<Order> getMyOrders(@RequestHeader(value = "X-User-Id", defaultValue = "guest") String username) {
        return orderService.getOrderForUser(username);
    }
}
