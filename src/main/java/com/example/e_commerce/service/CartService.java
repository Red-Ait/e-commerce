package com.example.e_commerce.service;

import com.example.e_commerce.exception.NotFoundException;
import com.example.e_commerce.model.Cart;
import com.example.e_commerce.model.CartItem;
import com.example.e_commerce.model.Product;
import com.example.e_commerce.repository.CartRepository;
import com.example.e_commerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;


    public Cart createCart() {
        Cart c = new Cart();
        return cartRepository.save(c);
    }


    public Cart getCart(Long id) {
        return cartRepository.findById(id).orElseThrow(() -> new NotFoundException("Cart not found"));
    }


    public Cart addItem(Long cartId, Long productId, int qty) {
        Cart cart = getCart(cartId);
        Product p = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found"));
        Optional<CartItem> existing = cart.getItems().stream().filter(it -> it.getProduct().getId().equals(productId)).findFirst();
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + qty);
        } else {
            CartItem item = CartItem.builder().product(p).quantity(qty).build();
            cart.getItems().add(item);
        }
        return cartRepository.save(cart);
    }


    public Cart updateItem(Long cartId, Long productId, int qty) {
        Cart cart = getCart(cartId);
        CartItem item = cart.getItems().stream().filter(it -> it.getProduct().getId().equals(productId)).findFirst().orElseThrow(() -> new NotFoundException("Item not in cart"));
        if (qty <= 0) cart.getItems().remove(item);
        else item.setQuantity(qty);
        return cartRepository.save(cart);
    }


    public Cart removeItem(Long cartId, Long productId) {
        Cart cart = getCart(cartId);
        cart.getItems().removeIf(it -> it.getProduct().getId().equals(productId));
        return cartRepository.save(cart);
    }


    public void deleteCart(Long cartId) {
        cartRepository.delete(getCart(cartId));
    }
}