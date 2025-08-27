package com.example.demo.service;

import com.example.demo.entity.UserAccount;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    public List<String> getAllUsers(){
        return List.of("Nicat", "Eldar");
    }
}
