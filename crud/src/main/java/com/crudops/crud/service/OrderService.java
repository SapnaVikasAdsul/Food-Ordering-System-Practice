package com.crudops.crud.service;

import com.crudops.crud.dto.CreateOrderRequest;
import com.crudops.crud.dto.OrderItemRequest;
import com.crudops.crud.model.CustomerOrder;
import com.crudops.crud.model.FoodItem;
import com.crudops.crud.model.OrderItem;
import com.crudops.crud.model.OrderStatus;
import com.crudops.crud.repository.CustomerOrderRepository;
import com.crudops.crud.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final FoodItemRepository foodItemRepository;

    public OrderService(CustomerOrderRepository orderRepository, FoodItemRepository foodItemRepository) {
        this.orderRepository = orderRepository;
        this.foodItemRepository = foodItemRepository;
    }

    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<CustomerOrder> getOrder(Long id) {
        return orderRepository.findById(id);
    }

    public Optional<CustomerOrder> placeOrder(CreateOrderRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            return Optional.empty();
        }

        CustomerOrder order = new CustomerOrder();
        order.setCustomerName(request.getCustomerName());
        order.setPhone(request.getPhone());
        order.setAddress(request.getAddress());

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest itemRequest : request.getItems()) {
            Optional<FoodItem> foodItemOptional = foodItemRepository.findById(itemRequest.getFoodItemId());
            if (foodItemOptional.isEmpty() || !foodItemOptional.get().isAvailable() || itemRequest.getQuantity() <= 0) {
                return Optional.empty();
            }

            FoodItem foodItem = foodItemOptional.get();
            BigDecimal itemTotal = foodItem.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            total = total.add(itemTotal);

            OrderItem orderItem = new OrderItem();
            orderItem.setFoodItem(foodItem);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setItemTotal(itemTotal);
            order.addItem(orderItem);
            
        }

        order.setTotalAmount(total);
        return Optional.of(orderRepository.save(order));
    }

    public Optional<CustomerOrder> updateOrderStatus(Long id, OrderStatus status) {
        return orderRepository.findById(id)
                .map(order -> {
                    order.setStatus(status);
                    return orderRepository.save(order);
                });
    }
}
