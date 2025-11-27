package com.example.techEcommerce_backend.repository;

import com.example.techEcommerce_backend.repository.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductRepository extends JpaRepository<Product, Long > {
}