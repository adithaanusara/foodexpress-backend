package com.foodexpress.backend.service;

import com.foodexpress.backend.dto.CategoryRequest;
import com.foodexpress.backend.entity.Category;
import com.foodexpress.backend.exception.ResourceNotFoundException;
import com.foodexpress.backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() { return categoryRepository.findAll(); }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    public Category createCategory(CategoryRequest request) {
        return categoryRepository.save(Category.builder().name(request.getName()).description(request.getDescription()).build());
    }

    public Category updateCategory(Long id, CategoryRequest request) {
        Category category = getCategoryById(id);
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) { categoryRepository.delete(getCategoryById(id)); }
}
