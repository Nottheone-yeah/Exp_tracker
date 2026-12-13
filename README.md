# 💰 Expense Tracker Web Application

A full-stack web application to track personal finances, manage daily expenses, and monitor budgets. Originally built as a Java Swing desktop app, it has been fully migrated to a modern web architecture using Spring Boot.

## 🚀 Technologies Used
* **Backend:** Java 21, Spring Boot, Spring Web
* **Database:** MySQL, JDBC (Data Access Object pattern)
* **Frontend:** HTML5, CSS3, Vanilla JavaScript
* **Charts:** Chart.js

## ✨ Features
* **User Authentication:** Secure login and registration system.
* **Dashboard Summary:** Real-time calculation of Total Income, Total Expenses, and Savings.
* **Transaction Management:** Add, view, edit, and delete income/expense records.
* **Visual Analytics:** Interactive Doughnut Chart showing expenses by category.
* **Dark Mode:** Toggle between light and dark themes (saved in browser local storage).
* **Responsive Tables:** Clean, scrollable UI for viewing transaction history.

## 🛠️ How to Run Locally

### 1. Database Setup
1. Open **MySQL Workbench**.
2. Create a new database named `expense_tracker`.
3. Run the SQL script located in `expense_tracker.sql` to create the tables and insert default categories.

### 2. Backend Configuration
1. Open `src/main/java/config/DBConnection.java`.
2. Update the `PASSWORD` variable to match your local MySQL root password.

### 3. Run the Application
1. Open the project in IntelliJ IDEA.
2. Locate `src/main/java/com/example/expenseweb/ExpenseWebApplication.java`.
3. Click the green **Run** button.
4. Open your browser and go to: `http://localhost:8080`

## 👥 Collaborators
* [Your Name/GitHub Username]
* [Teammate Name/GitHub Username]