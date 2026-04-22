package com.mouni.ecommerce.customer;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Setter
@Document
public class Customer {
    @Id
    private String id;
    private String fname;
    private String lname;
    private String email;
    private Address address;

}
