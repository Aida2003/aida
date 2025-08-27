package com.example.demo.controller;

import com.example.demo.model.UserResponseDto;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    UserService userService = new UserService(); // dependency injection ile evez et

    @GetMapping
    public List<String> getAllUsers() {
        return userService.getAllUsers();
    }

}
