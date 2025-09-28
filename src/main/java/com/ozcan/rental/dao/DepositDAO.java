package com.ozcan.rental.dao;

import com.ozcan.rental.model.Deposit;

import java.sql.*;
import java.time.LocalDate;

public class DepositDAO {
    private final String url = "jdbc:postgresql://localhost:5432/car_rental_db";
    private final String user = "postgres";
    private final String password = "648207";

    public void addDeposit(int rentalId, double amount) {
        String sql = "INSERT INTO deposits(rental_id, amount, paid_date) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, rentalId);
            stmt.setDouble(2, amount);
            stmt.setDate(3, Date.valueOf(LocalDate.now()));

            stmt.executeUpdate();
            System.out.println("Deposit eklendi: rentalId=" + rentalId + " amount=" + amount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addDeposit(Deposit d) {
    }
}
