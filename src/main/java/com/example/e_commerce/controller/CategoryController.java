package com.example.e_commerce.controller;

import com.example.e_commerce.dto.CreateCategoryRequest;
import com.example.e_commerce.model.Category;
import com.example.e_commerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService service;


    @GetMapping
    public List<Category> all() {
        return service.all();
    }


    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) {
        return service.get(id);
    }


    @PostMapping
    public Category create(@RequestBody CreateCategoryRequest req) {
        Category c = Category.builder().name(req.getName()).description(req.getDescription()).build();
        return service.create(c, req.getParentId());
    }


    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody CreateCategoryRequest req) {
        Category p = Category.builder().name(req.getName()).description(req.getDescription()).build();
        return service.update(id, p);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}