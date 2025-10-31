package org.example.inventory.event;

public record InventoryRejectedEvent(String orderID, String email) {}
