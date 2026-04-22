package com.mouni.ecommerce.orderLine;

import com.mouni.ecommerce.order.Order;

public record OrderLineRequest(
        Integer id,
        Integer productId,
        Integer orderId,
        double quantity
) {
}
