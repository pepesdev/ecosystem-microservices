package com.example.notificationservice.consumer;

import com.example.notificationservice.event.ProductCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductNotificationConsumer {

     @KafkaListener(
            topics = "product.created",
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(ProductCreatedEvent event) {
        log.info("Notification sent: product created with id={}, name={}, price={}",
                event.productId(),
                event.name(),
                event.price());
    }
}
