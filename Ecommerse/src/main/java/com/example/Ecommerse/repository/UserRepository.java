package com.example.Ecommerse.repository;


import com.example.Ecommerse.entity.User;
import com.example.Ecommerse.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by username
    Optional<User> findByUsername(String username);

    // Find all users by role
    List<User> findByRole(Role role);

    // Check if a user exists by username
    boolean existsByUsername(String username);
}
