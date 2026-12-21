/**
 * Category data access: in-memory storage for article categories
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.repository;

import com.bit235.homework_web.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CategoryRepository {
    private final List<Category> categoryList = new ArrayList<>();
    private int nextId = 4;

    // Initialize sample categories
    public CategoryRepository() {
        categoryList.add(new Category(1, "Community", "Community topics and discussions"));
        categoryList.add(new Category(2, "Programming", "Programming guides and tutorials"));
        categoryList.add(new Category(3, "Technology", "Technology and internet trends"));
    }

    public List<Category> findAll() {
        return new ArrayList<>(categoryList);
    }

    public Optional<Category> findById(Integer id) {
        return categoryList.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public void save(Category category) {
        category.setId(nextId++);
        categoryList.add(category);
    }
}
