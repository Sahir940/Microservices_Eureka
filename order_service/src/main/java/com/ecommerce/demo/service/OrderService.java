package com.ecommerce.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.demo.dto.OrderRequest;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order placeOrder(OrderRequest dto) {

        Order order = new Order();

        order.setUserId(dto.getUserId());
        order.setProductId(dto.getProductId());
        order.setQuantity(dto.getQuantity());
        order.setTotalAmount(dto.getTotalAmount());

        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order Not Found"));
    }

    public List<Order> getOrdersByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    public String cancelOrder(Long id) {

        Order order = getOrderById(id);

        order.setStatus("CANCELLED");

        repository.save(order);

        return "Order Cancelled Successfully";
    }
}