package com.example.ecommerce.service;

import com.example.ecommerce.dto.*;
import com.example.ecommerce.exception.NotFoundException;
import com.example.ecommerce.model.Category;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repo.CategoryRepository;
import com.example.ecommerce.repo.ProductRepository;
import com.example.ecommerce.util.Mappers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
  private final ProductRepository productRepo;
  private final CategoryRepository categoryRepo;

  public ProductService(ProductRepository productRepo, CategoryRepository categoryRepo) {
    this.productRepo = productRepo; this.categoryRepo = categoryRepo;
  }

  public Page<ProductResponse> list(Pageable pageable) {
    return productRepo.findAll(pageable).map(Mappers::toProductResponse);
  }

  public ProductResponse get(Long id) {
    Product p = productRepo.findById(id).orElseThrow(() -> new NotFoundException("Product %d not found".formatted(id)));
    return Mappers.toProductResponse(p);
  }

  @Transactional
  public ProductResponse create(ProductCreateRequest r) {
    Category c = categoryRepo.findByName(r.category()).orElseGet(() -> categoryRepo.save(Category.builder().name(r.category()).build()));
    Product p = Product.builder()
        .name(r.name()).description(r.description()).price(r.price()).stock(r.stock()).category(c).build();
    return Mappers.toProductResponse(productRepo.save(p));
  }

  @Transactional
  public ProductResponse update(Long id, ProductUpdateRequest r) {
    Product p = productRepo.findById(id).orElseThrow(() -> new NotFoundException("Product %d not found".formatted(id)));
    if (r.name() != null) p.setName(r.name());
    if (r.description() != null) p.setDescription(r.description());
    if (r.price() != null) p.setPrice(r.price());
    if (r.stock() != null) p.setStock(r.stock());
    if (r.category() != null) {
      Category c = categoryRepo.findByName(r.category()).orElseGet(() -> categoryRepo.save(Category.builder().name(r.category()).build()));
      p.setCategory(c);
    }
    return Mappers.toProductResponse(productRepo.save(p));
  }

  public void delete(Long id) {
    if (!productRepo.existsById(id)) throw new NotFoundException("Product %d not found".formatted(id));
    productRepo.deleteById(id);
  }
}
