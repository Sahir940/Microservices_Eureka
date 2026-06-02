package com.ecommerce.demo.controller;

import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.dto.LoginRequest;
import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(
            @RequestBody User user) {

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        Optional<User> user =
                service.login(
                        request.getEmail(),
                        request.getPassword());

        return user.isPresent()
                ? "Login Successful"
                : "Invalid Credentials";
    }
}