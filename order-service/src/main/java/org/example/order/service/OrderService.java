package org.example.order.service;

import org.example.order.dto.OrderRequest;
import org.example.order.event.OrderPlacedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public OrderService(KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String placeOrder(OrderRequest orderRequest) {
        String orderId = UUID.randomUUID().toString();
        OrderPlacedEvent orderPlacedEvent = new OrderPlacedEvent(
                orderId,
                orderRequest.email(),
                orderRequest.productName(),
                orderRequest.quantity()
        );

        kafkaTemplate.send("order-placed", orderPlacedEvent.orderId(), orderPlacedEvent);
        logger.info("Send order placed event: {}", orderPlacedEvent);

        return orderId;
    }
}
