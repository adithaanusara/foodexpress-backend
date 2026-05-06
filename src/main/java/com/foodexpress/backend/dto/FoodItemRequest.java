package com.foodexpress.backend.dto;

import lombok.Data;

@Data
public class FoodItemRequest {
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Long categoryId;
}
