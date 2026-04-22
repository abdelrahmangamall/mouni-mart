package com.mouni.ecommerce.customer;

import org.springframework.stereotype.Service;

@Service
public class CustomerMapper {
    public Customer toCustomer(CustomerRequest request) {

        if(request == null){
            return null;
        }

        return Customer.builder()
                .id(request.id())
                .address(request.address())
                .fname(request.fname())
                .lname(request.lname())
                .email(request.email())
                .build();
    }

    public CustomerResponse fromCustomer(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFname(),
                customer.getLname(),
                customer.getEmail(),
                customer.getAddress()
        );
    }
}
