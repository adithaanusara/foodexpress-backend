package com.foodexpress.backend.service;

import com.foodexpress.backend.dto.OrderRequest;
import com.foodexpress.backend.entity.*;
import com.foodexpress.backend.enums.OrderStatus;
import com.foodexpress.backend.exception.ResourceNotFoundException;
import com.foodexpress.backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final UserService userService;

    public Order placeOrder(Authentication authentication, OrderRequest request) {
        User user = userService.getCurrentUser(authentication);
        Cart cart = cartService.getMyCart(authentication);
        if (cart.getCartItems().isEmpty()) throw new RuntimeException("Cart is empty");

        Order order = Order.builder()
                .user(user)
                .deliveryAddress(request.getDeliveryAddress())
                .createdAt(LocalDateTime.now())
                .status(OrderStatus.PLACED)
                .totalAmount(0.0)
                .build();

        double total = 0.0;
        for (CartItem cartItem : cart.getCartItems()) {
            double price = cartItem.getFoodItem().getPrice();
            total += price * cartItem.getQuantity();
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .foodItem(cartItem.getFoodItem())
                    .quantity(cartItem.getQuantity())
                    .price(price)
                    .build();
            order.getOrderItems().add(orderItem);
        }
        order.setTotalAmount(total);
        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(cart);
        return savedOrder;
    }

    public List<Order> getMyOrders(Authentication authentication) {
        return orderRepository.findByUser(userService.getCurrentUser(authentication));
    }

    public List<Order> getAllOrders() { return orderRepository.findAll(); }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public Order updateStatus(Long id, OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        if (status == OrderStatus.DELIVERED) order.setDeliveredAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Order cancelMyOrder(Long id, Authentication authentication) {
        User user = userService.getCurrentUser(authentication);
        Order order = getOrderById(id);
        if (!order.getUser().getId().equals(user.getId())) throw new RuntimeException("You cannot cancel this order");
        if (order.getStatus() == OrderStatus.DELIVERED) throw new RuntimeException("Delivered order cannot be cancelled");
        order.setStatus(OrderStatus.CANCELLED);
        return orderRepository.save(order);
    }
}
