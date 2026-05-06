package com.foodexpress.backend.repository;

import com.foodexpress.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.foodexpress.backend.entity.User;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
