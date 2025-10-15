package com.example.e_commerce.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private String description;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;


    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Category> children = new HashSet<>();


    @ManyToMany(mappedBy = "categories")
    private Set<Product> products = new HashSet<>();


    public void addChild(Category child) {
        children.add(child);
        child.setParent(this);
    }


    public void removeChild(Category child) {
        children.remove(child);
        child.setParent(null);
    }
}