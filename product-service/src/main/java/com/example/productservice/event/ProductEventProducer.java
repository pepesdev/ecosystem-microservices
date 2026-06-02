package com.example.productservice.event;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductEventProducer {
     private static final String TOPIC = "product.created";

    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;

    public void sendProductCreatedEvent(ProductCreatedEvent event) {
        kafkaTemplate.send(TOPIC, event.productId().toString(), event);
    }
    
}
