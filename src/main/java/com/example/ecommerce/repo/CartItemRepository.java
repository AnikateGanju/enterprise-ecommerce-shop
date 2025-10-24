package com.example.ecommerce.repo;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Customer;
import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
  List<CartItem> findByCustomerId(Long customerId);
  Optional<CartItem> findByCustomerAndProduct(Customer c, Product p);
  void deleteByCustomerId(Long customerId);
}
