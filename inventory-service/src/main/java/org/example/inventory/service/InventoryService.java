package org.example.inventory.service;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.example.inventory.event.InventoryRejectedEvent;
import org.example.inventory.event.InventoryReservedEvent;
import org.example.inventory.logger.Loggable;
import org.example.order.event.OrderPlacedEvent;
import org.example.inventory.repository.InventoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

@Service
public class InventoryService {
    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    private final InventoryRepository inventoryRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public InventoryService(InventoryRepository inventoryRepository, KafkaTemplate<String, Object> kafkaTemplate) {
        this.inventoryRepository = inventoryRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Loggable
    @KafkaListener(topics = "order-placed")
    public void reserveInventory(OrderPlacedEvent orderPlacedEvent) {
        logger.info("Received order placed event: {}", orderPlacedEvent);
        try {
            inventoryRepository.deductStock(orderPlacedEvent);

            InventoryReservedEvent inventoryReservedEvent = new InventoryReservedEvent(
                    orderPlacedEvent.orderId(),
                    orderPlacedEvent.email()
            );

            kafkaTemplate.send("inventory-reserved", inventoryReservedEvent.orderID(), inventoryReservedEvent);
            logger.info("Send inventory reserved event: {}", inventoryReservedEvent);
        }
        catch (Exception e) {
            InventoryRejectedEvent inventoryRejectedEvent = new InventoryRejectedEvent(
                    orderPlacedEvent.orderId(),
                    orderPlacedEvent.email()
            );

//            ProducerRecord<String, Object> producerRecord = new ProducerRecord<>("inventory-rejected", inventoryRejectedEvent.orderID(), inventoryRejectedEvent);
//            producerRecord.headers().add("someHeader", String.valueOf(new Random().nextLong()).getBytes());
//            kafkaTemplate.send(producerRecord);
            CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send("inventory-rejected", inventoryRejectedEvent.orderID(), inventoryRejectedEvent);
            logger.info("Send inventory reserved event: {}", inventoryRejectedEvent);
            future.whenComplete(((stringObjectSendResult, throwable) -> {
                if (throwable != null) {
                    logger.error("Error sending inventory rejected event in thread {}", Thread.currentThread().getName());
                }
                else {
                    logger.error("Success sending inventory rejected event in thread {}", Thread.currentThread().getName());
                }
            }));
        }
    }
}
