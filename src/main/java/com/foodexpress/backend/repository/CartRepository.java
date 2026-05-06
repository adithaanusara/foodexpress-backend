package com.foodexpress.backend.repository;

import com.foodexpress.backend.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.foodexpress.backend.entity.User;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
