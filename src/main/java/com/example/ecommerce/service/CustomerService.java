package com.example.ecommerce.service;

import com.example.ecommerce.dto.*;
import com.example.ecommerce.exception.NotFoundException;
import com.example.ecommerce.model.Customer;
import com.example.ecommerce.repo.CustomerRepository;
import com.example.ecommerce.util.Mappers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
  private final CustomerRepository repo;
  public CustomerService(CustomerRepository repo) { this.repo = repo; }

  public Page<CustomerResponse> list(Pageable pageable) {
    return repo.findAll(pageable).map(Mappers::toCustomerResponse);
  }

  public CustomerResponse get(Long id) {
    Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer %d not found".formatted(id)));
    return Mappers.toCustomerResponse(c);
  }

  public CustomerResponse create(CustomerCreateRequest r) {
    Customer c = Customer.builder().name(r.name()).email(r.email()).build();
    return Mappers.toCustomerResponse(repo.save(c));
  }

  public CustomerResponse update(Long id, CustomerUpdateRequest r) {
    Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer %d not found".formatted(id)));
    if (r.name() != null) c.setName(r.name());
    if (r.email() != null) c.setEmail(r.email());
    return Mappers.toCustomerResponse(repo.save(c));
  }

  public void delete(Long id) {
    if (!repo.existsById(id)) throw new NotFoundException("Customer %d not found".formatted(id));
    repo.deleteById(id);
  }
}
