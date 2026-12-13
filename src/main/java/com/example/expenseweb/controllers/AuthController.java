package com.example.expenseweb.controllers;

import dao.UserDAO;
import models.User;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // This uses your exact same Java logic from the desktop app!
        User user = new UserDAO().login(username, password);

        if (user != null) {
            return "{\"status\": \"success\", \"userId\": " + user.getId() + "}";
        } else {
            return "{\"status\": \"error\", \"message\": \"Invalid username or password\"}";
        }
    }
}