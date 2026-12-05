package com.shivam.api_gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {
    @RequestMapping("/orders")
    public Mono<ResponseEntity<?>> orderServiceFallback() {
        return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "status", 503,
                        "service", "order-service",
                        "message","Order service is temporarily unavailable. Please try again shortly.",
                        "timestamp",Instant.now().toString()
                )));
    }

    @RequestMapping("/inventory")
    public Mono<ResponseEntity<?>> inventoryServiceFallback() {
        return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "status", 503,
                        "service", "inventory-service",
                        "message","Inventory service is temporarily unavailable. Please try again shortly.",
                        "timestamp",Instant.now().toString()
                )));
    }
}
