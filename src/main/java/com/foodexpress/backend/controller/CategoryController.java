package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.CategoryRequest;
import com.foodexpress.backend.entity.Category;
import com.foodexpress.backend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping public List<Category> getAll() { return categoryService.getAllCategories(); }
    @GetMapping("/{id}") public Category getById(@PathVariable Long id) { return categoryService.getCategoryById(id); }
    @PostMapping public Category create(@RequestBody CategoryRequest request) { return categoryService.createCategory(request); }
    @PutMapping("/{id}") public Category update(@PathVariable Long id, @RequestBody CategoryRequest request) { return categoryService.updateCategory(id, request); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { categoryService.deleteCategory(id); return "Category deleted successfully"; }
}
