package com.example.badapi.api;

import com.example.badapi.domain.Order;
import com.example.badapi.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {


    @Autowired
    private OrderService service;


    @PostMapping
    public ResponseEntity<?> create(@RequestBody Order order) {
        try {
            Order saved = service.create(order);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.ok("created");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable Long id) {
        Order found = service.findOne(id);
        return new ResponseEntity<>(found, HttpStatus.OK);
    }
}
