package com.mouni.ecommerce.order;

import com.mouni.ecommerce.customer.CustomerClient;
import com.mouni.ecommerce.exception.BusinessException;
import com.mouni.ecommerce.kafka.OrderConfirmation;
import com.mouni.ecommerce.kafka.OrderProducer;
import com.mouni.ecommerce.orderLine.OrderLineRequest;
import com.mouni.ecommerce.orderLine.OrderLineService;
import com.mouni.ecommerce.payment.PaymentClient;
import com.mouni.ecommerce.payment.PaymentRequest;
import com.mouni.ecommerce.product.ProductClient;
import com.mouni.ecommerce.product.PurchaseRequest;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final OrderMapper mapper;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;

    @Transactional
    public Integer createOrder(OrderRequest request) {

        //ckeck the customer --> OpenFeign
        var customer = this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order:: No Customer exists with the provided ID"));

        //purchase the products --> product-ms (RestTemplate)
        var purchaseProducts = this.productClient.purchaseProducts(request.products());

        //persist the order
        var order = this.repository.save(mapper.toOrder(request));

        // persist order lines
        for(PurchaseRequest purchaseRequest: request.products()){
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            purchaseRequest.productId(),
                            order.getId(),
                            purchaseRequest.quantity()
                    )
            );
        }
        // todo start payment process
        var paymentRequest = new PaymentRequest(
                request.totalAmount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer
        );

        paymentClient.requestOrderPayment(paymentRequest);


        // send the order congirmation --> notification-ms (kafka)
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.totalAmount(),
                        request.paymentMethod(),
                        customer,
                        purchaseProducts
                ));

        return order.getId();
    }

    public OrderResponse findById(Integer id) {
       return repository.findById(id)
                .map(mapper::fromOrder)
                .orElseThrow(()->new EntityNotFoundException(String.format("No order found with provided ID: %d",id)));

    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::fromOrder)
                .collect(Collectors.toList());
    }
}
