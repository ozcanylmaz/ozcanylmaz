package com.ozcan.rental.dao;

import com.ozcan.rental.model.Car;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {
    private final String url = "jdbc:postgresql://localhost:5432/car_rental_db";
    private final String user = "postgres";
    private final String password = "648207";

    public void addCar(Car c) {
        String sql = "INSERT INTO cars(brand, model, plate_number, daily_price, available) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getBrand());
            stmt.setString(2, c.getModel());
            stmt.setString(3, c.getPlateNumber());
            stmt.setDouble(4, c.getDailyPrice());
            stmt.setBoolean(5, c.isAvailable());
            stmt.executeUpdate();
        } catch(SQLException e) { e.printStackTrace(); }
    }

    public List<Car> getAllCars() {
        List<Car> list = new ArrayList<>();
        String sql = "SELECT * FROM cars";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()) {
                Car c = new Car(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("plate_number"),
                        rs.getDouble("daily_price"),
                        rs.getBoolean("available")
                );
                list.add(c);
            }

        } catch(SQLException e) { e.printStackTrace(); }
        return list;
    }
}
