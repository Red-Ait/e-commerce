package com.example.e_commerce.service;

import com.example.e_commerce.exception.NotFoundException;
import com.example.e_commerce.model.Category;
import com.example.e_commerce.model.Product;
import com.example.e_commerce.repository.CategoryRepository;
import com.example.e_commerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    public Product create(Product p, List<Long> categoryIds) {
        if (categoryIds != null) {
            for (Long cid : categoryIds) {
                Category c = categoryRepository.findById(cid).orElseThrow(() -> new NotFoundException("Category not found: " + cid));
                p.getCategories().add(c);
                c.getProducts().add(p);
            }
        }
        return productRepository.save(p);
    }


    public Product update(Long id, Product payload) {
        Product existing = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        existing.setName(payload.getName());
        existing.setPrice(payload.getPrice());
        existing.setStock(payload.getStock());
        return productRepository.save(existing);
    }


    public void delete(Long id) {
        productRepository.delete(productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found")));
    }


    public void attachCategory(Long productId, Long categoryId) {
        Product p = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found"));
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new NotFoundException("Category not found"));
        p.addCategory(c);
        productRepository.save(p);
    }


    public void detachCategory(Long productId, Long categoryId) {
        Product p = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found"));
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new NotFoundException("Category not found"));
        p.removeCategory(c);
        productRepository.save(p);
    }


    public List<Product> all() {
        return productRepository.findAll();
    }

    public Product get(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
    }
}