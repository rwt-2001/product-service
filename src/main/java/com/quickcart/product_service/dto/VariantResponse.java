package com.quickcart.product_service.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class VariantResponse {

    private Long id;
    private String name;
    private BigDecimal price;
    private Integer stock;
}