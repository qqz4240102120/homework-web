/**
 * Category service: business logic for category operations
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.service;

import com.bit235.homework_web.model.Category;
import com.bit235.homework_web.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Integer id) {
        return categoryRepository.findById(id);
    }

    public void createCategory(Category category) {
        categoryRepository.save(category);
    }
}
