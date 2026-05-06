package com.foodexpress.backend.controller;

import com.foodexpress.backend.entity.User;
import com.foodexpress.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class UserController {
    private final UserService userService;

    @GetMapping("/me") public User me(Authentication authentication) { return userService.getCurrentUser(authentication); }
    @GetMapping public List<User> getAllUsers() { return userService.getAllUsers(); }
    @GetMapping("/{id}") public User getUser(@PathVariable Long id) { return userService.getUserById(id); }
    @DeleteMapping("/{id}") public String deleteUser(@PathVariable Long id) { userService.deleteUser(id); return "User deleted successfully"; }
}
