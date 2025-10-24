package com.example.ecommerce.dto;

import jakarta.validation.constraints.*;

public record CustomerCreateRequest(
  @NotBlank String name,
  @Email @NotBlank String email
) {}
