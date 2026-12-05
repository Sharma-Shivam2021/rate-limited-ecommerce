package com.shivam.inventory_service.controller;

import com.shivam.inventory_service.model.Product;
import com.shivam.inventory_service.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final ProductRepository productRepository;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        product.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(productRepository.save(product));
    }

    @GetMapping
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    @PostMapping("/reserve")
    @Transactional
    public ResponseEntity<?> reserverStock(@RequestParam String skuCode, @RequestParam int quantity) {
        return productRepository.findBySkuCode(skuCode)
                .map(product -> {
                    if (product.getAvailableQuantity() < quantity) {
                        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("reserved", false, "message", "Insufficient stock for SKU: " + skuCode));
                    }
                    product.setAvailableQuantity(product.getAvailableQuantity() - quantity);
                    productRepository.save(product);
                    return ResponseEntity.ok(Map.<String, Object>of("reserved", true, "skuCode", skuCode, "remainingQuantity", product.getAvailableQuantity()));
                }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("reserved", false, "message", "SKU not found: " + skuCode)));
    }
}
