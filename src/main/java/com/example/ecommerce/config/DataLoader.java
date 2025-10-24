package com.example.ecommerce.config;

import com.example.ecommerce.model.*;
import com.example.ecommerce.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {

  @Bean
  CommandLineRunner seed(CategoryRepository categories, ProductRepository products, CustomerRepository customers) {
    return args -> {
      var electronics = categories.save(Category.builder().name("Electronics").build());
      var apparel = categories.save(Category.builder().name("Apparel").build());

      products.save(Product.builder().name("Wireless Mouse").description("2.4G ergonomic")
          .price(new BigDecimal("19.99")).stock(200).category(electronics).build());
      products.save(Product.builder().name("Mechanical Keyboard").description("Hot-swappable switches")
          .price(new BigDecimal("79.99")).stock(120).category(electronics).build());
      products.save(Product.builder().name("Graphic T-Shirt").description("100% cotton")
          .price(new BigDecimal("14.99")).stock(300).category(apparel).build());

      customers.save(Customer.builder().name("Alice").email("alice@example.com").build());
      customers.save(Customer.builder().name("Bob").email("bob@example.com").build());
    };
  }
}
