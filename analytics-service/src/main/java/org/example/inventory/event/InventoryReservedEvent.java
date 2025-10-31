package org.example.inventory.event;

public record InventoryReservedEvent(String orderID, String email) {}
