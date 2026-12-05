package com.shivam.order_services.service;

import com.shivam.order_services.dao.ReserveResponse;
import com.shivam.order_services.model.Order;
import com.shivam.order_services.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final RestClient inventoryRestClient;

    public Order placeOrder(String username, String skuCode, int quantity) {
        try {
            ReserveResponse response = inventoryRestClient.post()
                    .uri(uriBuilder -> uriBuilder.path("/api/inventory/reserve")
                            .queryParam("skuCode", skuCode)
                            .queryParam("quantity", quantity)
                            .build())
                    .retrieve()
                    .body(ReserveResponse.class);
            if (response == null || !response.reserved()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Unable to reserve inventory");
            }
        } catch (HttpClientErrorException.Conflict | HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product unavailable or out of stock: " + skuCode);
        }
        Order order = Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .username(username)
                .skuCode(skuCode)
                .quantity(quantity)
                .status("CONFIRMED")
                .createdAt(LocalDateTime.now())
                .build();

        return orderRepository.save(order);
    }

    public List<Order> getOrderForUser(String username) {
        return orderRepository.findByUsername(username);
    }
}
