package com.example.ecommerce.util;

import com.example.ecommerce.dto.*;
import com.example.ecommerce.model.*;

import java.util.stream.Collectors;

public class Mappers {
  public static ProductResponse toProductResponse(Product p) {
    return new ProductResponse(
      p.getId(),
      p.getName(),
      p.getDescription(),
      p.getPrice(),
      p.getStock(),
      p.getCategory() != null ? p.getCategory().getName() : null
    );
  }

  public static CustomerResponse toCustomerResponse(Customer c) {
    return new CustomerResponse(c.getId(), c.getName(), c.getEmail());
  }

  public static OrderResponse toOrderResponse(OrderEntity o) {
    return new OrderResponse(
      o.getId(),
      o.getCustomer().getId(),
      o.getItems().stream().map(i -> new OrderItemResponse(
        i.getProduct().getId(),
        i.getProduct().getName(),
        i.getQuantity(),
        i.getPrice()
      )).collect(Collectors.toList()),
      o.getTotal(),
      o.getStatus(),
      o.getCreatedAt()
    );
  }
}
