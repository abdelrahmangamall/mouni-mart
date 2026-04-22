package com.mouni.ecommerce.notification;

import com.mouni.ecommerce.payment.PaymentMethod;

import java.math.BigDecimal;

public record PaymentNotificationRequest(
        String orderReference,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        String customerFname,
        String customerLname,
        String cutomerEmail
) {
}
