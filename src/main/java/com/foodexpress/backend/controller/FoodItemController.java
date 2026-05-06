package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.FoodItemRequest;
import com.foodexpress.backend.entity.FoodItem;
import com.foodexpress.backend.enums.FoodStatus;
import com.foodexpress.backend.service.FoodItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class FoodItemController {
    private final FoodItemService foodItemService;

    @GetMapping public List<FoodItem> getAllFoods(@RequestParam(required = false) Long categoryId) {
        return categoryId == null ? foodItemService.getAllFoods() : foodItemService.getFoodsByCategory(categoryId);
    }
    @GetMapping("/{id}") public FoodItem getFoodById(@PathVariable Long id) { return foodItemService.getFoodById(id); }
    @PostMapping public FoodItem createFood(@RequestBody FoodItemRequest request) { return foodItemService.createFood(request); }
    @PutMapping("/{id}") public FoodItem updateFood(@PathVariable Long id, @RequestBody FoodItemRequest request) { return foodItemService.updateFood(id, request); }
    @PatchMapping("/{id}/status") public FoodItem updateStatus(@PathVariable Long id, @RequestParam FoodStatus status) { return foodItemService.updateStatus(id, status); }
    @DeleteMapping("/{id}") public String deleteFood(@PathVariable Long id) { foodItemService.deleteFood(id); return "Food item deleted successfully"; }
}
