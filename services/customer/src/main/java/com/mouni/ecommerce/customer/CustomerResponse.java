package com.mouni.ecommerce.customer;

import org.springframework.data.annotation.Id;

public record CustomerResponse(
    String id,
    String fname,
    String lname,
    String email,
    Address address

) {
}
