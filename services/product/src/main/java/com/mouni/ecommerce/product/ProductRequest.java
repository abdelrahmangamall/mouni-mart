package com.mouni.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(

        Integer id,
        @NotNull(message = "Product name id required")
        String name,
        @NotNull(message = "Product description id required")
        String description,
        @Positive(message = "available quantity should be positive")
        double availableQuantity,
        @Positive(message = "price should be positive")
        BigDecimal price,
        @NotNull(message = "Product category id required")
        Integer categoryId
) {
}
