package com.example.ecommerce.controller;

import com.example.ecommerce.dto.OrderResponse;
import com.example.ecommerce.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
  private final OrderService service;
  public OrderController(OrderService service) { this.service = service; }

  @GetMapping
  public List<OrderResponse> list() { return service.list(); }

  @GetMapping("/{id}")
  public OrderResponse get(@PathVariable Long id) { return service.get(id); }

  @GetMapping("/customer/{customerId}")
  public List<OrderResponse> listForCustomer(@PathVariable Long customerId) { return service.listForCustomer(customerId); }

  @PostMapping("/customer/{customerId}/checkout")
  @ResponseStatus(HttpStatus.CREATED)
  public OrderResponse checkout(@PathVariable Long customerId) { return service.checkout(customerId); }
}
