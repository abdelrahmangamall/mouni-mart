package com.mouni.ecommerce.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;

public record CustomerRequest(

        String id,
        @NotNull(message = "Customer firstname is required")
        String fname,
        @NotNull(message = "Customer lasttname is required")

        String lname,
        @NotNull(message = "Customer email is required")
        @Email(message = "Customer email is not a valid email address")
        String email,
        Address address

) {



}
