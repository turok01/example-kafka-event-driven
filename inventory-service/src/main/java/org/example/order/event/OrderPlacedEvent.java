package org.example.order.event;

public record OrderPlacedEvent(String orderId, String email, String productName, Integer quantity) {}
