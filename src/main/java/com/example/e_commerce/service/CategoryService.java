package com.example.e_commerce.service;

import com.example.e_commerce.exception.NotFoundException;
import com.example.e_commerce.model.Category;
import com.example.e_commerce.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;


    public Category create(Category c, Long parentId) {
        if (parentId != null) {
            Category parent = categoryRepository.findById(parentId)
                    .orElseThrow(() -> new NotFoundException("Parent category not found"));
            parent.addChild(c);
        }
        return categoryRepository.save(c);
    }


    public Category update(Long id, Category payload) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        existing.setName(payload.getName());
        existing.setDescription(payload.getDescription());
        return categoryRepository.save(existing);
    }


    public void delete(Long id) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        if (existing.getParent() != null) {
            existing.getParent().removeChild(existing);
        }
        categoryRepository.delete(existing);
    }


    public List<Category> all() {
        return categoryRepository.findAll();
    }


    public Category get(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
    }
}