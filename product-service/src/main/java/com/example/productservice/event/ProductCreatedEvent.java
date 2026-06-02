package com.example.productservice.event;

import java.math.BigDecimal;

public record ProductCreatedEvent(
        Long productId,
        String name,
        BigDecimal price
) {
}