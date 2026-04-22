package com.mouni.ecommerce.kafka.order;

public record Customer(
        String id,
        String fname,
        String lname,
        String email
) {
}
