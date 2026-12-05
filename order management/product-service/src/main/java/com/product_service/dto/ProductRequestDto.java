package com.product_service.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.math.BigInteger;

public record ProductRequestDto(

        @NotBlank(message = "Product name is required")
        @Size(max = 150, message = "Product name can not exceed 150 characters")
        String name,

        @NotBlank(message = "SKU is required")
        @Size(max = 50, message = "SKU can not exceed 50 characters")
        String sku,

        @NotBlank(message = "Description is required")
        @Size(max = 1000, message = " Description can not exceed 1000 characters ")
        String description,

        @NotBlank(message = "price is required")
        @DecimalMin(value = "0.01", message = "price must be greater then zero")
        @Digits(integer = 10, fraction = 2, message = "Price must have up to 10 digits ")
        BigDecimal price,

        @NotBlank(message = "stock quantity is required")
        @PositiveOrZero(message = "Stock quantity can not be negative")
        Integer stockQuantity
) {
}
