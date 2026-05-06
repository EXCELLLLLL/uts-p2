package com.p2.uts.domain.repository;

import com.p2.uts.domain.model.Product;
import java.util.List;
import java.util.Optional;
public interface ProductRepository {
    Product save(Product product);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    void deleteById(Long id);
}
