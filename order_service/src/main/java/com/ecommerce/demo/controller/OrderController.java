package com.ecommerce.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.dto.OrderRequest;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order placeOrder(
            @Valid @RequestBody OrderRequest dto) {

        return service.placeOrder(dto);
    }

    @GetMapping
    public List<Order> getAllOrders() {

        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrder(
            @PathVariable Long id) {

        return service.getOrderById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(
            @PathVariable Long userId) {

        return service.getOrdersByUser(userId);
    }

    @PutMapping("/cancel/{id}")
    public String cancelOrder(
            @PathVariable Long id) {

        return service.cancelOrder(id);
    }
}