package com.quickcart.product_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class ProductResponse {
    private Long productId;
    private String name;
    private String description;
    private String categoryName;
    private String status;

    private List<VariantResponse> variants;
}
