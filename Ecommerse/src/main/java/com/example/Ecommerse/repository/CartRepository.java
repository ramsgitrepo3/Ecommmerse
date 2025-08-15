package com.example.Ecommerse.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerse.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
