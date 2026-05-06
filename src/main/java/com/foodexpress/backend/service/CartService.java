package com.foodexpress.backend.service;

import com.foodexpress.backend.dto.CartItemRequest;
import com.foodexpress.backend.entity.Cart;
import com.foodexpress.backend.entity.CartItem;
import com.foodexpress.backend.entity.FoodItem;
import com.foodexpress.backend.entity.User;
import com.foodexpress.backend.enums.FoodStatus;
import com.foodexpress.backend.exception.ResourceNotFoundException;
import com.foodexpress.backend.repository.CartItemRepository;
import com.foodexpress.backend.repository.CartRepository;
import com.foodexpress.backend.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final FoodItemRepository foodItemRepository;
    private final UserService userService;

    public Cart getMyCart(org.springframework.security.core.Authentication authentication) {
        User user = userService.getCurrentUser(authentication);
        return cartRepository.findByUser(user).orElseGet(() -> cartRepository.save(Cart.builder().user(user).build()));
    }

    public Cart addItem(org.springframework.security.core.Authentication authentication, CartItemRequest request) {
        Cart cart = getMyCart(authentication);
        FoodItem food = foodItemRepository.findById(request.getFoodItemId()).orElseThrow(() -> new ResourceNotFoundException("Food item not found"));
        if (food.getStatus() == FoodStatus.OUT_OF_STOCK) throw new RuntimeException("Food item is out of stock");

        CartItem existing = cart.getCartItems().stream().filter(item -> item.getFoodItem().getId().equals(food.getId())).findFirst().orElse(null);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + request.getQuantity());
            cartItemRepository.save(existing);
        } else {
            CartItem cartItem = CartItem.builder().cart(cart).foodItem(food).quantity(request.getQuantity()).build();
            cart.getCartItems().add(cartItem);
            cartItemRepository.save(cartItem);
        }
        return getMyCart(authentication);
    }

    public Cart updateItem(Long cartItemId, Integer quantity, org.springframework.security.core.Authentication authentication) {
        Cart cart = getMyCart(authentication);
        CartItem item = cartItemRepository.findById(cartItemId).orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        if (!item.getCart().getId().equals(cart.getId())) throw new RuntimeException("You cannot update this cart item");
        item.setQuantity(quantity);
        cartItemRepository.save(item);
        return getMyCart(authentication);
    }

    public Cart removeItem(Long cartItemId, org.springframework.security.core.Authentication authentication) {
        Cart cart = getMyCart(authentication);
        CartItem item = cartItemRepository.findById(cartItemId).orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        if (!item.getCart().getId().equals(cart.getId())) throw new RuntimeException("You cannot remove this cart item");
        cartItemRepository.delete(item);
        return getMyCart(authentication);
    }

    public void clearCart(Cart cart) {
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }
}
