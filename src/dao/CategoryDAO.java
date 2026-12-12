package dao;

import config.DBConnection;
import models.Category;
import java.sql.*;
import java.util.*;

public class CategoryDAO {
    public List<Category> getByType(String type) {
        List<Category> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM categories WHERE type=?")) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Category cat = new Category();
                cat.setId(rs.getInt("id"));
                cat.setName(rs.getString("name"));
                cat.setType(rs.getString("type"));
                list.add(cat);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}