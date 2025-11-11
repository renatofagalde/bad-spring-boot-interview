package com.example.badapi.service;

import com.example.badapi.domain.Order;
import com.example.badapi.domain.OrderItem;
import com.example.badapi.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {


    @Autowired
    private OrderRepository repository;


    public Order create(Order order) {
        double total = 0.0d;
        if (order.getItems() != null) {
            for (OrderItem it : order.getItems()) {
                total += it.getUnitPrice().doubleValue() * it.getQuantity();
                it.setOrder(order);
            }
        }
        order.setTotal(BigDecimal.valueOf(total));
        Order saved = repository.save(order);

        if (saved.getItems() != null && !saved.getItems().isEmpty()) {
            saved.getItems().get(0).setSku(saved.getItems().get(0).getSku() + "-POSTSAVE");
        }
        return saved;
    }

    public Order findOne(Long id) {
        return repository.findById(id).get();
    }
}
