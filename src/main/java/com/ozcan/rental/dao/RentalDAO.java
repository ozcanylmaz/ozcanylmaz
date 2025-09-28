package com.ozcan.rental.dao;

import com.ozcan.rental.model.Rental;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {
    private final String url = "jdbc:postgresql://localhost:5432/car_rental_db";
    private final String user = "postgres";
    private final String password = "648207";

    public void addRental(Rental r) {
        String sql = "INSERT INTO rentals(user_id, car_id, rental_date, return_date, total_price) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, r.getUserId());
            stmt.setInt(2, r.getVehicleId());
            stmt.setDate(3, Date.valueOf(r.getRentalDate()));
            stmt.setDate(4, r.getReturnDate() != null ? Date.valueOf(r.getReturnDate()) : null);
            stmt.setDouble(5, r.getTotalPrice());

            stmt.executeUpdate();
        } catch(SQLException e) { e.printStackTrace(); }
    }

    public List<Rental> getAllRentals() {
        List<Rental> list = new ArrayList<>();
        String sql = "SELECT * FROM rentals";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()) {
                Rental r = new Rental(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("car_id"),
                        "Car", // Şu anda sadece car
                        rs.getDate("rental_date").toLocalDate(),
                        rs.getDate("return_date") != null ? rs.getDate("return_date").toLocalDate() : null,
                        rs.getDouble("total_price")
                );
                list.add(r);
            }
        } catch(SQLException e) { e.printStackTrace(); }
        return list;
    }
}
