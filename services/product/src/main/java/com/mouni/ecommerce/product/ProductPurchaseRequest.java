package com.mouni.ecommerce.product;

import jakarta.validation.constraints.NotNull;

public record ProductPurchaseRequest(

      @NotNull(message = "Product is mandatory")
      Integer productId,

      @NotNull(message = "Quantity is mandatory")
      double quantity
) {
}
