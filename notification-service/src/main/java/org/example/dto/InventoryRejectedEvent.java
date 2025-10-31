package org.example.dto;

public record InventoryRejectedEvent(String orderID, String email) {}
