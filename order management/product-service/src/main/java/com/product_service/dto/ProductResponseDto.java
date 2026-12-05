package com.product_service.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public record ProductResponseDto(
        Long id,
        String name,
        String sku,
        String description,
        BigDecimal price,
        Integer stockQuantity
) {
}
