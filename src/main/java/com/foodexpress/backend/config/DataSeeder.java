package com.foodexpress.backend.config;

import com.foodexpress.backend.entity.Category;
import com.foodexpress.backend.entity.FoodItem;
import com.foodexpress.backend.entity.User;
import com.foodexpress.backend.enums.FoodStatus;
import com.foodexpress.backend.enums.UserRole;
import com.foodexpress.backend.repository.CategoryRepository;
import com.foodexpress.backend.repository.FoodItemRepository;
import com.foodexpress.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final FoodItemRepository foodItemRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@foodexpress.com")) {
            userRepository.save(User.builder()
                    .fullName("FoodExpress Admin")
                    .email("admin@foodexpress.com")
                    .password(passwordEncoder.encode("123456"))
                    .phone("0770000000")
                    .role(UserRole.ADMIN)
                    .build());
        }

        if (categoryRepository.count() == 0) {
            Category pizza = categoryRepository.save(Category.builder().name("Pizza").description("Hot and cheesy pizzas").build());
            Category burger = categoryRepository.save(Category.builder().name("Burger").description("Fresh burgers").build());
            Category rice = categoryRepository.save(Category.builder().name("Rice & Koththu").description("Sri Lankan meals").build());

            foodItemRepository.save(FoodItem.builder().name("Chicken Pizza").description("Hot pizza with extra cheese and chicken toppings.").price(1800.0).imageUrl("https://images.unsplash.com/photo-1513104890138-7c749659a591").status(FoodStatus.AVAILABLE).category(pizza).build());
            foodItemRepository.save(FoodItem.builder().name("Cheese Burger").description("Fresh burger with cheese, sauce, and crispy fries.").price(1200.0).imageUrl("https://images.unsplash.com/photo-1568901346375-23c9450c58cd").status(FoodStatus.AVAILABLE).category(burger).build());
            foodItemRepository.save(FoodItem.builder().name("Chicken Rice & Koththu").description("Spicy rice and koththu mixed with vegetables, egg, chicken and sauces.").price(950.0).imageUrl("https://images.unsplash.com/photo-1603133872878-684f208fb84b").status(FoodStatus.AVAILABLE).category(rice).build());
        }
    }
}
