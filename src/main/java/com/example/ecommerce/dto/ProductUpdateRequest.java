package com.example.ecommerce.dto;

import java.math.BigDecimal;

public record ProductUpdateRequest(
  String name,
  String description,
  BigDecimal price,
  Integer stock,
  String category
) {}
