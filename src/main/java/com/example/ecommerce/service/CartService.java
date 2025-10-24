package com.example.ecommerce.service;

import com.example.ecommerce.dto.CartItemResponse;
import com.example.ecommerce.dto.AddToCartRequest;
import com.example.ecommerce.exception.NotFoundException;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repo.CartItemRepository;
import com.example.ecommerce.repo.CustomerRepository;
import com.example.ecommerce.repo.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {
  private final CartItemRepository cartRepo;
  private final CustomerRepository customerRepo;
  private final ProductRepository productRepo;

  public CartService(CartItemRepository cartRepo, CustomerRepository customerRepo, ProductRepository productRepo) {
    this.cartRepo = cartRepo; this.customerRepo = customerRepo; this.productRepo = productRepo;
  }

  public List<CartItemResponse> viewCart(Long customerId) {
    return cartRepo.findByCustomerId(customerId).stream()
        .map(ci -> new CartItemResponse(ci.getId(), ci.getProduct().getId(), ci.getProduct().getName(), ci.getQuantity()))
        .toList();
  }

  @Transactional
  public List<CartItemResponse> addToCart(Long customerId, AddToCartRequest r) {
    Customer c = customerRepo.findById(customerId).orElseThrow(() -> new NotFoundException("Customer %d not found".formatted(customerId)));
    Product p = productRepo.findById(r.productId()).orElseThrow(() -> new NotFoundException("Product %d not found".formatted(r.productId())));
    cartRepo.findByCustomerAndProduct(c, p).ifPresentOrElse(ci -> {
      ci.setQuantity(ci.getQuantity() + r.quantity());
      cartRepo.save(ci);
    }, () -> {
      cartRepo.save(CartItem.builder().customer(c).product(p).quantity(r.quantity()).build());
    });
    return viewCart(customerId);
  }

  @Transactional
  public void removeItem(Long customerId, Long cartItemId) {
    CartItem ci = cartRepo.findById(cartItemId).orElseThrow(() -> new NotFoundException("Cart item %d not found".formatted(cartItemId)));
    if (!ci.getCustomer().getId().equals(customerId)) {
      throw new NotFoundException("Cart item does not belong to customer");
    }
    cartRepo.delete(ci);
  }

  @Transactional
  public void clearCart(Long customerId) {
    cartRepo.deleteByCustomerId(customerId);
  }
}
