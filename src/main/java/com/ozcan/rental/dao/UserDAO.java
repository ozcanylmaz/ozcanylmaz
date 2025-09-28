package com.ozcan.rental.dao;

import com.ozcan.rental.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private final String url = "jdbc:postgresql://localhost:5432/car_rental_db";
    private final String user = "postgres";
    private final String password = "648207";

    public void addUser(User u) {
        String sql = "INSERT INTO users(name, email, password_hash, role, is_corporate, date_of_birth) VALUES (?, ?, ?, ?, ?, ?)";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getName());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getPasswordHash());
            stmt.setString(4, u.getRole());
            stmt.setBoolean(5, u.isCorporate());
            stmt.setDate(6, u.getDateOfBirth() != null ? Date.valueOf(u.getDateOfBirth()) : null);

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()) {
                User u = new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("role"),
                        rs.getBoolean("is_corporate"),
                        rs.getDate("date_of_birth") != null ? rs.getDate("date_of_birth").toLocalDate() : null
                );
                list.add(u);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
