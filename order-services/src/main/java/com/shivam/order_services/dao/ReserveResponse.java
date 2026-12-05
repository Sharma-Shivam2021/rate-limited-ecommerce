package com.shivam.order_services.dao;

public record ReserveResponse(boolean reserved, String skuCode, Integer remainingQuantity, String message) {
}
