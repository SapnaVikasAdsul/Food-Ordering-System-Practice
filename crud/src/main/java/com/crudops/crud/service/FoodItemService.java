package com.crudops.crud.service;

import com.crudops.crud.model.FoodItem;
import com.crudops.crud.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public List<FoodItem> getAvailableFoodItems() {
        return foodItemRepository.findByAvailableTrue();
    }

    public Optional<FoodItem> getFoodItem(Long id) {
        return foodItemRepository.findById(id);
    }

    public FoodItem createFoodItem(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public Optional<FoodItem> updateFoodItem(Long id, FoodItem updatedFoodItem) {
        return foodItemRepository.findById(id)
                .map(foodItem -> {
                    foodItem.setName(updatedFoodItem.getName());
                    foodItem.setDescription(updatedFoodItem.getDescription());
                    foodItem.setPrice(updatedFoodItem.getPrice());
                    foodItem.setAvailable(updatedFoodItem.isAvailable());
                    return foodItemRepository.save(foodItem);
                });
    }

    public boolean deleteFoodItem(Long id) {
        if (!foodItemRepository.existsById(id)) {
            return false;
        }
        foodItemRepository.deleteById(id);
        return true;
    }
}
