package com.example.techEcommerce_backend.repository;

import com.example.techEcommerce_backend.repository.entity.Order;
import com.example.techEcommerce_backend.repository.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IOrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findAllByUserOrderByCreatedDateDesc(User user);
}
