package com.crudops.crud.controller;

import com.crudops.crud.dto.CreateOrderRequest;
import com.crudops.crud.exception.BadRequestException;
import com.crudops.crud.exception.ResourceNotFoundException;
import com.crudops.crud.model.CustomerOrder;
import com.crudops.crud.model.OrderStatus;
import com.crudops.crud.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public CustomerOrder getOrder(@PathVariable Long id) {
        return orderService.getOrder(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @PostMapping
    public CustomerOrder placeOrder(@RequestBody CreateOrderRequest request) {
        return orderService.placeOrder(request)
                .orElseThrow(() -> new BadRequestException("Order must contain valid and available food items"));
    }

    @PatchMapping("/{id}/status/{status}")
    public CustomerOrder updateOrderStatus(@PathVariable Long id, @PathVariable OrderStatus status) {
        return orderService.updateOrderStatus(id, status)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }
}
