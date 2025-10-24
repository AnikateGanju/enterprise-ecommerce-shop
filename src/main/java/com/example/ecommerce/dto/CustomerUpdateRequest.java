package com.example.ecommerce.dto;

import jakarta.validation.constraints.Email;

public record CustomerUpdateRequest(
  String name,
  @Email String email
) {}
