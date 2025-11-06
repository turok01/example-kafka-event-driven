package org.example.order.dto;

public record OrderRequest(String email, String productName, Integer quantity) {}
