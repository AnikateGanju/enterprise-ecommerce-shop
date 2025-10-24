package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderResponse;
import com.example.ecommerce.exception.NotFoundException;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repo.CartItemRepository;
import com.example.ecommerce.repo.CustomerRepository;
import com.example.ecommerce.repo.OrderRepository;
import com.example.ecommerce.util.Mappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
  private final OrderRepository orderRepo;
  private final CartItemRepository cartRepo;
  private final CustomerRepository customerRepo;

  public OrderService(OrderRepository orderRepo, CartItemRepository cartRepo, CustomerRepository customerRepo) {
    this.orderRepo = orderRepo; this.cartRepo = cartRepo; this.customerRepo = customerRepo;
  }

  public List<OrderResponse> list() {
    return orderRepo.findAll().stream().map(Mappers::toOrderResponse).toList();
  }

  public List<OrderResponse> listForCustomer(Long customerId) {
    return orderRepo.findByCustomerId(customerId).stream().map(Mappers::toOrderResponse).toList();
  }

  public OrderResponse get(Long id) {
    OrderEntity o = orderRepo.findById(id).orElseThrow(() -> new NotFoundException("Order %d not found".formatted(id)));
    return Mappers.toOrderResponse(o);
  }

  @Transactional
  public OrderResponse checkout(Long customerId) {
    var customer = customerRepo.findById(customerId).orElseThrow(() -> new NotFoundException("Customer %d not found".formatted(customerId)));
    var cartItems = cartRepo.findByCustomerId(customerId);
    if (cartItems.isEmpty()) throw new NotFoundException("Cart is empty");

    OrderEntity order = new OrderEntity();
    order.setCustomer(customer);
    order.setStatus(OrderStatus.NEW);

    BigDecimal total = BigDecimal.ZERO;
    for (CartItem ci : cartItems) {
      OrderItem oi = new OrderItem();
      oi.setOrder(order);
      oi.setProduct(ci.getProduct());
      oi.setQuantity(ci.getQuantity());
      oi.setPrice(ci.getProduct().getPrice());
      total = total.add(ci.getProduct().getPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
      order.getItems().add(oi);

      // Decrease stock (basic)
      ci.getProduct().setStock(ci.getProduct().getStock() - ci.getQuantity());
    }
    order.setTotal(total);
    var saved = orderRepo.save(order);
    cartRepo.deleteByCustomerId(customerId);
    return Mappers.toOrderResponse(saved);
  }
}
