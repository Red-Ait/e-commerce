package com.example.e_commerce.controller;

import com.example.e_commerce.dto.CreateProductRequest;
import com.example.e_commerce.model.Product;
import com.example.e_commerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;


    @GetMapping
    public List<Product> all() {
        return service.all();
    }


    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return service.get(id);
    }


    @PostMapping
    public Product create(@RequestBody CreateProductRequest req) {
        Product p = Product.builder().name(req.getName()).price(req.getPrice()).stock(req.getStock()).build();
        return service.create(p, req.getCategoryIds() == null ? null : List.copyOf(req.getCategoryIds()));
    }


    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody CreateProductRequest req) {
        Product p = Product.builder().name(req.getName()).price(req.getPrice()).stock(req.getStock()).build();
        return service.update(id, p);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }


    @PostMapping("/{productId}/categories/{categoryId}")
    public void attach(@PathVariable Long productId, @PathVariable Long categoryId) {
        service.attachCategory(productId, categoryId);
    }


    @DeleteMapping("/{productId}/categories/{categoryId}")
    public void detach(@PathVariable Long productId, @PathVariable Long categoryId) {
        service.detachCategory(productId, categoryId);
    }
}