package com.example.Ecommerse.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerse.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
