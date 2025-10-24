package com.example.ecommerce.exception;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

public record ApiError(Instant timestamp, int status, String error, String message, String path, Map<String,String> validation) {
  public static ApiError of(HttpStatus s, String message, String path) {
    return new ApiError(Instant.now(), s.value(), s.getReasonPhrase(), message, path, null);
  }
}
