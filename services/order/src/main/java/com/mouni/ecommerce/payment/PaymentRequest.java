package com.mouni.ecommerce.payment;

import com.mouni.ecommerce.customer.CustomerResponse;
import com.mouni.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderReference,
        CustomerResponse customer
) {
}
