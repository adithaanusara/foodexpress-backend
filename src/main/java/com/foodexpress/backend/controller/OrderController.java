package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.OrderRequest;
import com.foodexpress.backend.dto.UpdateOrderStatusRequest;
import com.foodexpress.backend.entity.Order;
import com.foodexpress.backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class OrderController {
    private final OrderService orderService;

    @PostMapping public Order placeOrder(Authentication authentication, @RequestBody OrderRequest request) { return orderService.placeOrder(authentication, request); }
    @GetMapping("/my") public List<Order> getMyOrders(Authentication authentication) { return orderService.getMyOrders(authentication); }
    @GetMapping public List<Order> getAllOrders() { return orderService.getAllOrders(); }
    @GetMapping("/{id}") public Order getOrder(@PathVariable Long id) { return orderService.getOrderById(id); }
    @PatchMapping("/{id}/status") public Order updateStatus(@PathVariable Long id, @RequestBody UpdateOrderStatusRequest request) { return orderService.updateStatus(id, request.getStatus()); }
    @PatchMapping("/{id}/cancel") public Order cancelMyOrder(@PathVariable Long id, Authentication authentication) { return orderService.cancelMyOrder(id, authentication); }
}
