package com.crudops.crud;

import com.crudops.crud.model.FoodItem;
import com.crudops.crud.repository.FoodItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FoodItemRepository foodItemRepository;

    public DataSeeder(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    @Override
    public void run(String... args) {
        if (foodItemRepository.count() > 0) {
            return;
        }

        foodItemRepository.save(new FoodItem("Margherita Pizza", "Cheese pizza with tomato sauce", new BigDecimal("249.00"), true));
        foodItemRepository.save(new FoodItem("Veg Burger", "Burger with veggie patty", new BigDecimal("149.00"), true));
        foodItemRepository.save(new FoodItem("Paneer Biryani", "Biryani with paneer and spices", new BigDecimal("199.00"), true));
    }
}
