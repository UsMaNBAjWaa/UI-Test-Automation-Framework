package com.automation.utils;

import com.automation.config.ConfigManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBHelper {
    public static List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        
        String url = ConfigManager.get("db.url");
        String user = ConfigManager.get("db.user");
        String password = ConfigManager.get("db.password");
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM products")) {
            
            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        return names;
    }
}