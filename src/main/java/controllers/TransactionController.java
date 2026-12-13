package com.example.expenseweb.controllers;

import dao.TransactionDAO;
import models.Transaction;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @GetMapping("/{userId}")
    public List<Transaction> getTransactions(@PathVariable int userId) {
        return new TransactionDAO().getByUser(userId);
    }

    @GetMapping("/summary/{userId}/{month}")
    public Map<String, Double> getSummary(@PathVariable int userId, @PathVariable String month) {
        TransactionDAO dao = new TransactionDAO();
        double income = dao.getMonthlyTotal(userId, month, "INCOME");
        double expense = dao.getMonthlyTotal(userId, month, "EXPENSE");

        Map<String, Double> summary = new HashMap<>();
        summary.put("income", income);
        summary.put("expense", expense);
        summary.put("savings", income - expense);
        return summary;
    }

    @PostMapping
    public String addTransaction(@RequestBody Transaction t) {
        boolean success = new TransactionDAO().add(t);
        return success ? "{\"status\":\"success\"}" : "{\"status\":\"error\"}";
    }

    // --- NEW UPDATE METHOD ADDED HERE ---
    @PutMapping
    public String updateTransaction(@RequestBody Transaction t) {
        boolean success = new TransactionDAO().update(t);
        return success ? "{\"status\":\"success\"}" : "{\"status\":\"error\"}";
    }

    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable int id) {
        boolean success = new TransactionDAO().delete(id);
        return success ? "{\"status\":\"success\"}" : "{\"status\":\"error\"}";
    }
}