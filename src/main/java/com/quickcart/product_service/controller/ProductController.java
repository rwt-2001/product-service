package com.quickcart.product_service.controller;

import org.springframework.web.bind.annotation.RestController;

import com.quickcart.product_service.dto.CreateProductRequest;
import com.quickcart.product_service.dto.CreateVariantRequest;
import com.quickcart.product_service.dto.ProductResponse;
import com.quickcart.product_service.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public ProductResponse create(@Valid @RequestBody CreateProductRequest request,
            @RequestHeader("X-User-Id") Long sellerId,
            @RequestHeader("X-User-Role") String role) {
        if (!role.equalsIgnoreCase("SELLER")) {
            throw new RuntimeException("Invalid Operation");
        }
        return productService.createProduct(request, sellerId);
    }

    @PostMapping("/{productId}/variants")
    public ProductResponse addVariant(
            @PathVariable Long productId,
            @Valid @RequestBody CreateVariantRequest request,
            @RequestHeader("X-User-Id") Long sellerId) {
        return productService.addVariant(productId, request, sellerId);
    }

    @GetMapping("/{productId}")
    public ProductResponse getProduct(@PathVariable Long productId) {
        return productService.getProduct(productId);
    }

    @GetMapping
    public Page<ProductResponse> getAll(Pageable pageable) {
        return productService.getAllProducts(pageable);
    }

    @GetMapping("/category/{categoryId}")
    public Page<ProductResponse> getByCategory(
            @PathVariable Long categoryId,
            Pageable pageable) {
        return productService.getByCategory(categoryId, pageable);
    }

    @GetMapping("/search")
    public Page<ProductResponse> search(@RequestParam String query, Pageable pageable) {
        return productService.search(query, pageable);
    }

}
