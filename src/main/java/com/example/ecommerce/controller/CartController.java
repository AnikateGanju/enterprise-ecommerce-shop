package com.example.ecommerce.controller;

import com.example.ecommerce.dto.AddToCartRequest;
import com.example.ecommerce.dto.CartItemResponse;
import com.example.ecommerce.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers/{customerId}/cart")
public class CartController {
  private final CartService service;
  public CartController(CartService service) { this.service = service; }

  @GetMapping
  public List<CartItemResponse> view(@PathVariable Long customerId) {
    return service.viewCart(customerId);
  }

  @PostMapping("/items")
  @ResponseStatus(HttpStatus.CREATED)
  public List<CartItemResponse> add(@PathVariable Long customerId, @Valid @RequestBody AddToCartRequest r) {
    return service.addToCart(customerId, r);
  }

  @DeleteMapping("/items/{cartItemId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void remove(@PathVariable Long customerId, @PathVariable Long cartItemId) {
    service.removeItem(customerId, cartItemId);
  }

  @DeleteMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void clear(@PathVariable Long customerId) {
    service.clearCart(customerId);
  }
}
