package com.mouni.ecommerce.kafka.order;

import java.math.BigDecimal;

public record Producet(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        double quantity
)
{
}
