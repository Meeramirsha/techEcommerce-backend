package com.example.techEcommerce_backend.controller;

import com.example.techEcommerce_backend.dto.ResponseDto;
import com.example.techEcommerce_backend.dto.user.RegisterDto;
import com.example.techEcommerce_backend.dto.user.SignInDto;
import com.example.techEcommerce_backend.dto.user.SignInResponseDto;
import com.example.techEcommerce_backend.exceptions.AuthenticationFailException;
import com.example.techEcommerce_backend.exceptions.CustomException;
import com.example.techEcommerce_backend.repository.IUserRepository;
import com.example.techEcommerce_backend.repository.entity.User;
import com.example.techEcommerce_backend.service.AuthenticationService;
import com.example.techEcommerce_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    IUserRepository userRepository;

    @Autowired
    AuthenticationService authenticationService;

    @Autowired
    UserService userService;

    @GetMapping("/all")
    public List<User> findAllUser(@RequestParam("token") String token) throws AuthenticationFailException {
        authenticationService.authenticate(token);
        return userRepository.findAll();
    }

    @PostMapping("/signup")
    public ResponseDto register(@RequestBody RegisterDto registerDto)  throws CustomException {
        return userService.register(registerDto);
    }

    @PostMapping("/signin")
    public SignInResponseDto signIn(@RequestBody SignInDto signInDto) {
        return  userService.signIn(signInDto);
    }
}
