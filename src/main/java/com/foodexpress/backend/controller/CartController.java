package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.CartItemRequest;
import com.foodexpress.backend.entity.Cart;
import com.foodexpress.backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class CartController {
    private final CartService cartService;

    @GetMapping public Cart getMyCart(Authentication authentication) { return cartService.getMyCart(authentication); }
    @PostMapping("/items") public Cart addItem(Authentication authentication, @RequestBody CartItemRequest request) { return cartService.addItem(authentication, request); }
    @PutMapping("/items/{cartItemId}") public Cart updateItem(@PathVariable Long cartItemId, @RequestParam Integer quantity, Authentication authentication) { return cartService.updateItem(cartItemId, quantity, authentication); }
    @DeleteMapping("/items/{cartItemId}") public Cart removeItem(@PathVariable Long cartItemId, Authentication authentication) { return cartService.removeItem(cartItemId, authentication); }
}
