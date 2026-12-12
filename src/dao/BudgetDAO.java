package dao;

import config.DBConnection;
import java.sql.*;

public class BudgetDAO {
    public void setBudget(int userId, String ym, double limit) {
        String sql = "INSERT INTO budgets (user_id, month_year, limit_amount) VALUES (?,?,?) " +
                "ON DUPLICATE KEY UPDATE limit_amount=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, ym);
            ps.setDouble(3, limit);
            ps.setDouble(4, limit);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public double getBudget(int userId, String ym) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT limit_amount FROM budgets WHERE user_id=? AND month_year=?")) {
            ps.setInt(1, userId); ps.setString(2, ym);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}