package com.mouni.ecommerce.kafka;

import com.mouni.ecommerce.customer.CustomerResponse;
import com.mouni.ecommerce.order.PaymentMethod;
import com.mouni.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse response,
        List<PurchaseResponse> products

) {

}
