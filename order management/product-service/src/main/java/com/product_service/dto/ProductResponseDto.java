package com.product_service.dto;

import java.math.BigInteger;

public record ProductResponseDto(
        Long id,
        String name,
        String sku,
        String description,
        BigInteger price,
        Integer stockQuantity
) {
}
