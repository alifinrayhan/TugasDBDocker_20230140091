package com.example.Pratikum7.controller;


import com.example.Pratikum7.model.User;
import com.example.Pratikum7.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String createUser(@RequestParam User request) {
        userService.addUser(request);
        return "User create succesfull";
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/{id}")
    public String deleteUser (@PathVariable String id) {
        userService.deleteUser(id);
        return "User deleted succesfull";
    }

    @GetMapping("/{id}")
    public User getUserbyid(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public String updateUser(@PathVariable  String id, @RequestParam User request) {
        userService.updateUser(id, request);
        return "User update succesfull";
    }
}
