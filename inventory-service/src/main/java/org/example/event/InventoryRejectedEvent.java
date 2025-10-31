package org.example.event;

public record InventoryRejectedEvent(String orderID, String email) {}
