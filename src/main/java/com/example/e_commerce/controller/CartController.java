package com.example.e_commerce.controller;

import com.example.e_commerce.dto.CartItemRequest;
import com.example.e_commerce.dto.CartResponse;
import com.example.e_commerce.model.Cart;
import com.example.e_commerce.model.CartItem;
import com.example.e_commerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartService service;


    @PostMapping
    public Cart create() {
        return service.createCart();
    }


    @GetMapping("/{id}")
    public CartResponse get(@PathVariable Long id) {
        Cart cart = service.getCart(id);
        return CartResponse.builder()
                .cartId(cart.getId())
                .items(cart.getItems().stream().map(this::toLine).collect(Collectors.toList()))
                .total(cart.total())
                .build();
    }


    @PostMapping("/{id}/items")
    public Cart addItem(@PathVariable Long id, @RequestBody CartItemRequest req) {
        return service.addItem(id, req.getProductId(), req.getQuantity());
    }


    @PutMapping("/{id}/items")
    public Cart updateItem(@PathVariable Long id, @RequestBody CartItemRequest req) {
        return service.updateItem(id, req.getProductId(), req.getQuantity());
    }


    @DeleteMapping("/{id}/items/{productId}")
    public Cart removeItem(@PathVariable Long id, @PathVariable Long productId) {
        return service.removeItem(id, productId);
    }


    @DeleteMapping("/{id}")
    public void deleteCart(@PathVariable Long id) {
        service.deleteCart(id);
    }


    private CartResponse.CartLine toLine(CartItem it) {
        return CartResponse.CartLine.builder()
                .productId(it.getProduct().getId())
                .productName(it.getProduct().getName())
                .quantity(it.getQuantity())
                .price(it.getProduct().getPrice())
                .subtotal(it.subtotal())
                .build();
    }
}