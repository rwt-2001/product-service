package com.quickcart.product_service.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.quickcart.product_service.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    public Optional<Product> findById(Long id);

    Page<Product> findAll(Pageable pageable);

    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    Page<Product> findByNameContainingIgnoreCase(String query, Pageable pageable);
}
