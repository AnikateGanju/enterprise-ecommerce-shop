package com.example.ecommerce.controller;

import com.example.ecommerce.dto.*;
import com.example.ecommerce.service.CustomerService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerService service;
  public CustomerController(CustomerService service) { this.service = service; }

  @GetMapping
  public Object list(@PageableDefault(size = 10, sort = "id") Pageable pageable) {
    return service.list(pageable);
  }

  @GetMapping("/{id}")
  public CustomerResponse get(@PathVariable Long id) { return service.get(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public CustomerResponse create(@Valid @RequestBody CustomerCreateRequest r) { return service.create(r); }

  @PatchMapping("/{id}")
  public CustomerResponse update(@PathVariable Long id, @RequestBody CustomerUpdateRequest r) { return service.update(id, r); }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { service.delete(id); }
}
