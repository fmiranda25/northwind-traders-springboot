package com.pluralsight.northwind_traders_springboot.service;


import com.pluralsight.northwind_traders_springboot.model.Category;
import com.pluralsight.northwind_traders_springboot.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;


    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(int categoryId) {
        return categoryRepository.findById(categoryId);
    }

    public Category createCategory(Category Category) {
        return categoryRepository.save(Category);
    }

    public void deleteCategoryById(int CategoryId) {
        categoryRepository.deleteById(CategoryId);
    }

    public List<Category> getCategoryByCategoryName(int categoryId) {
        return categoryRepository.findByCategoryId(categoryId);
    }

}
