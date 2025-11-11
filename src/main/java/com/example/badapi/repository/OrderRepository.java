package com.example.badapi.repository;

import com.example.badapi.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query(value = "SELECT * FROM orders WHERE created_at IS NOT NULL", nativeQuery = true)
    List<Order> findAllHavingCreatedAt();
}
