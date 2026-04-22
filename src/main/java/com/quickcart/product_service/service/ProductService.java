package com.quickcart.product_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.quickcart.product_service.dto.CreateProductRequest;
import com.quickcart.product_service.dto.CreateVariantRequest;
import com.quickcart.product_service.dto.ProductResponse;
import com.quickcart.product_service.entity.Category;
import com.quickcart.product_service.entity.Product;
import com.quickcart.product_service.entity.ProductVariant;
import com.quickcart.product_service.mapper.ProductMapper;
import com.quickcart.product_service.repository.CategoryRepository;
import com.quickcart.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public ProductResponse createProduct(CreateProductRequest request, Long sellerId) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = productRepository.save(ProductMapper.toEntity(request, category, sellerId));

        return ProductMapper.toResponse(product);
    }

    public ProductResponse addVariant(Long productId, CreateVariantRequest request, Long sellerId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getSellerId().equals(sellerId)) {
            throw new RuntimeException("You are not authorized to add variant to this product");
        }

        ProductVariant variant = new ProductVariant();
        variant.setName(request.getName());
        variant.setPrice(request.getPrice());
        variant.setStock(request.getStock());
        variant.setProduct(product);
        variant.setCreatedAt(LocalDateTime.now());

        product.getVariants().add(variant);

        Product saved = productRepository.save(product);

        return ProductMapper.toResponse(saved);
    }

    public ProductResponse getProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return ProductMapper.toResponse(product);
    }

    public Category createCategory(String name) {

        if (categoryRepository.existsByName(name)) {
            throw new RuntimeException("Category already exists");
        }

        Category category = new Category();
        category.setName(name);
        category.setCreatedAt(LocalDateTime.now());
        categoryRepository.save(category);
        return category;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        Page<Product> product = productRepository.findAll(pageable);

        return product.map(ProductMapper::toResponse);
    }

    public Page<ProductResponse> getByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryId(categoryId, pageable)
                .map(ProductMapper::toResponse);
    }

    public Page<ProductResponse> search(String query, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(query, pageable)
                .map(ProductMapper::toResponse);
    }
}
