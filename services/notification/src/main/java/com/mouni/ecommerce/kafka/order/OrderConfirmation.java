package com.mouni.ecommerce.kafka.order;

import com.mouni.ecommerce.kafka.payment.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderRefernce,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        Customer customer,
        List<Producet> producers
) {
}
