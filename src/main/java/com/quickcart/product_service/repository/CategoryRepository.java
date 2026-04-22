package com.quickcart.product_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickcart.product_service.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    public Optional<Category> findById(Long id);

    public boolean existsByName(String name);
}
