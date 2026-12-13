package com.example.expenseweb.controllers;

import dao.CategoryDAO;
import models.Category;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @GetMapping("/{type}")
    public List<Category> getCategories(@PathVariable String type) {
        return new CategoryDAO().getByType(type);
    }
}