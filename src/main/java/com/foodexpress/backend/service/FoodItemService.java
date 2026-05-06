package com.foodexpress.backend.service;

import com.foodexpress.backend.dto.FoodItemRequest;
import com.foodexpress.backend.entity.Category;
import com.foodexpress.backend.entity.FoodItem;
import com.foodexpress.backend.enums.FoodStatus;
import com.foodexpress.backend.exception.ResourceNotFoundException;
import com.foodexpress.backend.repository.CategoryRepository;
import com.foodexpress.backend.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodItemService {
    private final FoodItemRepository foodItemRepository;
    private final CategoryRepository categoryRepository;

    public List<FoodItem> getAllFoods() { return foodItemRepository.findAll(); }

    public List<FoodItem> getFoodsByCategory(Long categoryId) { return foodItemRepository.findByCategoryId(categoryId); }

    public FoodItem getFoodById(Long id) {
        return foodItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Food item not found"));
    }

    public FoodItem createFood(FoodItemRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        FoodItem food = FoodItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .imageUrl(request.getImageUrl())
                .status(FoodStatus.AVAILABLE)
                .category(category)
                .build();
        return foodItemRepository.save(food);
    }

    public FoodItem updateFood(Long id, FoodItemRequest request) {
        FoodItem food = getFoodById(id);
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());
        food.setImageUrl(request.getImageUrl());
        food.setCategory(category);
        return foodItemRepository.save(food);
    }

    public FoodItem updateStatus(Long id, FoodStatus status) {
        FoodItem food = getFoodById(id);
        food.setStatus(status);
        return foodItemRepository.save(food);
    }

    public void deleteFood(Long id) { foodItemRepository.delete(getFoodById(id)); }
}
