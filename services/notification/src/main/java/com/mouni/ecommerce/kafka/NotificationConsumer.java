package com.mouni.ecommerce.kafka;

import com.mouni.ecommerce.email.EmailService;
import com.mouni.ecommerce.kafka.order.OrderConfirmation;
import com.mouni.ecommerce.kafka.payment.PaymentConfirmation;
import com.mouni.ecommerce.notification.Notification;
import com.mouni.ecommerce.notification.NotificationRepository;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.mouni.ecommerce.notification.NotificationType.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {
    private final NotificationRepository repository;
    private final EmailService service;


    @KafkaListener(topics = "payment-topic")
    public void consumePaymentSuccessNotification(PaymentConfirmation paymentConfirmation){
        log.info(String.format("Consuming the message from payment-topic Topic:: %s", paymentConfirmation));
        repository.save(
                Notification.builder()
                        .type(PAYMENT_CONFIRMATION)
                        .notificationDate(LocalDateTime.now())
                        .paymentConfirmation(paymentConfirmation)
                        .build()
        );
        // todo send email
        var customerName= paymentConfirmation.customerfname() + " " + paymentConfirmation.customerlname();
        try {
            service.sentPaymentSuccessEmail(
                    paymentConfirmation.customerEmail(),
                    customerName,
                    paymentConfirmation.amount(),
                    paymentConfirmation.orderReference()
            );
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    @KafkaListener(topics = "order-topic")
    public void consumeOrderConfirmationNotification(OrderConfirmation orderConfirmation){
        log.info(String.format("Consuming the message from payment-topic Topic:: %s", orderConfirmation));
        repository.save(
                Notification.builder()
                        .type(ORDER_CONFIRMATION)
                        .notificationDate(LocalDateTime.now())
                        .orderconfirmation(orderConfirmation)
                        .build()
        );
        // todo send email
        var customerName= orderConfirmation.customer().fname() + " " + orderConfirmation.customer().lname();
        try {
            service.sentPaymentSuccessEmail(
                    orderConfirmation.customer().email(),
                    customerName,
                    orderConfirmation.totalAmount(),
                    orderConfirmation.orderRefernce()
            );
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

}
