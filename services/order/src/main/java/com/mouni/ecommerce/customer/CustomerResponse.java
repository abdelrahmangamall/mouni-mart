package com.mouni.ecommerce.customer;

public record CustomerResponse(
        String id,
        String fname,
        String lname,
        String email
) {

}
