package com.example.techEcommerce_backend.repository;

import com.example.techEcommerce_backend.repository.entity.Wish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IWishRepository extends JpaRepository<Wish, Integer> {
    List<Wish> findAllByUserIdOrderByCreatedDateDesc(Long userId);

    void delete(Wish wish);
}
