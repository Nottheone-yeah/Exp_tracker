package dao;

import config.DBConnection;
import models.Transaction;
import java.sql.*;
import java.util.*;

public class TransactionDAO {

    public boolean add(Transaction t) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO transactions (user_id,category_id,type,amount,description,transaction_date) " +
                             "VALUES (?,?,?,?,?,?)")) {
            ps.setInt(1, t.getUserId());
            ps.setInt(2, t.getCategoryId());
            ps.setString(3, t.getType());
            ps.setDouble(4, t.getAmount());
            ps.setString(5, t.getDescription());
            ps.setDate(6, t.getDate());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // --- THIS IS THE MISSING METHOD THAT FIXES THE ERROR ---
    public boolean update(Transaction t) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE transactions SET category_id=?, type=?, amount=?, description=?, transaction_date=? WHERE id=?")) {
            ps.setInt(1, t.getCategoryId());
            ps.setString(2, t.getType());
            ps.setDouble(3, t.getAmount());
            ps.setString(4, t.getDescription());
            ps.setDate(5, t.getDate());
            ps.setInt(6, t.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    // -------------------------------------------------------

    public boolean delete(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM transactions WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public List<Transaction> getByUser(int userId) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT t.*, c.name AS cat_name FROM transactions t " +
                "JOIN categories c ON t.category_id=c.id " +
                "WHERE t.user_id=? ORDER BY t.transaction_date DESC, t.id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Transaction> getByUserAndMonth(int userId, String ym) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT t.*, c.name AS cat_name FROM transactions t " +
                "JOIN categories c ON t.category_id=c.id " +
                "WHERE t.user_id=? AND DATE_FORMAT(t.transaction_date,'%Y-%m')=? " +
                "ORDER BY t.transaction_date DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, ym);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public double getMonthlyTotal(int userId, String ym, String type) {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM transactions " +
                "WHERE user_id=? AND type=? AND DATE_FORMAT(transaction_date,'%Y-%m')=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId); ps.setString(2, type); ps.setString(3, ym);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public Map<String, Double> getExpensesByCategory(int userId, String ym) {
        Map<String, Double> map = new LinkedHashMap<>();
        String sql = "SELECT c.name, SUM(t.amount) AS total FROM transactions t " +
                "JOIN categories c ON t.category_id=c.id " +
                "WHERE t.user_id=? AND t.type='EXPENSE' AND DATE_FORMAT(t.transaction_date,'%Y-%m')=? " +
                "GROUP BY c.name ORDER BY total DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId); ps.setString(2, ym);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) map.put(rs.getString("name"), rs.getDouble("total"));
        } catch (SQLException e) { e.printStackTrace(); }
        return map;
    }

    private Transaction map(ResultSet rs) throws SQLException {
        Transaction t = new Transaction();
        t.setId(rs.getInt("id"));
        t.setUserId(rs.getInt("user_id"));
        t.setCategoryId(rs.getInt("category_id"));
        t.setCategoryName(rs.getString("cat_name"));
        t.setType(rs.getString("type"));
        t.setAmount(rs.getDouble("amount"));
        t.setDescription(rs.getString("description"));
        t.setDate(rs.getDate("transaction_date"));
        return t;
    }
}