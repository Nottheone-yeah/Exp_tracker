package models;

import java.sql.Date;

public class Transaction {
    private int id, userId, categoryId;
    private String categoryName, type, description;
    private double amount;
    private Date date;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String n) { this.categoryName = n; }
    public String getType() { return type; }
    public void setType(String t) { this.type = t; }
    public double getAmount() { return amount; }
    public void setAmount(double a) { this.amount = a; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public Date getDate() { return date; }
    public void setDate(Date d) { this.date = d; }
}