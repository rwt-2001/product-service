package com.quickcart.product_service.mapper;

import java.time.LocalDateTime;
import java.util.List;

import com.quickcart.product_service.dto.CreateProductRequest;
import com.quickcart.product_service.dto.ProductResponse;
import com.quickcart.product_service.dto.VariantResponse;
import com.quickcart.product_service.entity.Category;
import com.quickcart.product_service.entity.Product;
import com.quickcart.product_service.entity.ProductStatus;
import com.quickcart.product_service.entity.ProductVariant;

public class ProductMapper {

    public static Product toEntity(CreateProductRequest request, Category category, Long sellerId) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(category);
        product.setSellerId(sellerId);
        product.setStatus(ProductStatus.ACTIVE);
        product.setCreatedAt(LocalDateTime.now());
        return product;
    }

    public static VariantResponse toVariantResponse(ProductVariant variant) {
        VariantResponse response = new VariantResponse();
        response.setId(variant.getId());
        response.setName(variant.getName());
        response.setPrice(variant.getPrice());
        response.setStock(variant.getStock());
        return response;
    }

    public static ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setProductId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setCategoryName(
                product.getCategory() != null ? product.getCategory().getName() : null);
        response.setStatus(product.getStatus().name());

        List<VariantResponse> variants = product.getVariants()
                .stream()
                .map(ProductMapper::toVariantResponse)
                .toList();

        response.setVariants(variants);

        return response;
    }
}
