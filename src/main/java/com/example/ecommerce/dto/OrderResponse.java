package com.example.ecommerce.dto;

import com.example.ecommerce.model.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(Long id, Long customerId, List<OrderItemResponse> items, BigDecimal total, OrderStatus status, Instant createdAt) {}
