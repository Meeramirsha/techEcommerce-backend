package com.example.techEcommerce_backend.repository;

import com.example.techEcommerce_backend.repository.entity.AuthenticationToken;
import com.example.techEcommerce_backend.repository.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITokenRepository extends JpaRepository<AuthenticationToken, Long> {
    AuthenticationToken findTokenByUser(User user);
    AuthenticationToken findTokenByToken(String token);
}
