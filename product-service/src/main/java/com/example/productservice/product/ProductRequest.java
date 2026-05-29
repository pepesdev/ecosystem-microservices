package com.example.productservice.product;

import java.math.BigDecimal;

public record ProductRequest (
        String name,
        BigDecimal price
) {
}
