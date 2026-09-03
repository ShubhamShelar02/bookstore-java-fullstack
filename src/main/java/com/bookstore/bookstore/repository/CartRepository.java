package com.bookstore.bookstore.repository;

import com.bookstore.bookstore.model.Cart;
import com.bookstore.bookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
