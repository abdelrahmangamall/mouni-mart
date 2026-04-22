package com.mouni.ecommerce.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public record Customer(
        String id,
        @NotNull(message = "Firstname is required")
        String fname,
        @NotNull(message = "Lastname is required")
        String lname,
        @NotNull(message = "Email is required")
        @Email(message = "the Customer is not correctly formatted")
        String email
) {
}
