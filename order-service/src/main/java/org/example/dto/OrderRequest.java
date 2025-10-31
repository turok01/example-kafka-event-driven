package org.example.dto;

public record OrderRequest(String email, String productName, Integer quantity) {}
