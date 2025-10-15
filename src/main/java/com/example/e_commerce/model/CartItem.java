package com.example.e_commerce.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    private Product product;


    private Integer quantity;


    public BigDecimal subtotal() {
        if (product == null || product.getPrice() == null || quantity == null) return BigDecimal.ZERO;
        return product.getPrice().multiply(java.math.BigDecimal.valueOf(quantity));
    }
}