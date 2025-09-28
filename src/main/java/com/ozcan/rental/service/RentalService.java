package com.ozcan.rental.service;

import com.ozcan.rental.dao.RentalDAO;
import com.ozcan.rental.model.Car;
import com.ozcan.rental.model.User;
import com.ozcan.rental.dao.DepositDAO;

import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class RentalService {
    private final String url = "jdbc:postgresql://localhost:5432/car_rental_db";
    private final String dbUser = "postgres";
    private final String dbPassword = "648207";

    public RentalService(RentalDAO rentalDAO, Object dep1ositService) {
    }

    public void addRental(User user, Car car, LocalDate rentalDate, LocalDate returnDate) {
        DepositDAO depositDAO = new DepositDAO();

        int age = Period.between(user.getDateOfBirth(), LocalDate.now()).getYears();

        double depositAmount = 0;
        if (car.getValue() > 2000000) {
            if (age < 30) {
                System.out.println(" 30 yaşından küçük kullanıcı 2M üstü araç kiralayamaz!");
                return;
            } else {
                depositAmount = car.getDailyPrice() * 0.10;
                System.out.println(" Bu araç için %10 depozito gerekiyor: " + depositAmount);
            }
        }

        if (user.isCorporate()) {
            long days = ChronoUnit.DAYS.between(rentalDate, returnDate);
            if (days < 30) {
                System.out.println(" Kurumsal hesap en az 1 ay kiralama yapabilir!");
                return;
            }
        }

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {
            String sql = "INSERT INTO rentals(user_id, car_id, rental_date, return_date, total_price) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                long days = ChronoUnit.DAYS.between(rentalDate, returnDate);
                double totalPrice = car.getDailyPrice() * days;

                stmt.setInt(1, user.getId());
                stmt.setInt(2, car.getId());
                stmt.setDate(3, Date.valueOf(rentalDate));
                stmt.setDate(4, Date.valueOf(returnDate));
                stmt.setDouble(5, totalPrice);

                stmt.executeUpdate();

                ResultSet rs = stmt.getGeneratedKeys();
                int rentalId = 0;
                if (rs.next()) rentalId = rs.getInt(1);

                System.out.println(" Rental eklendi: userId=" + user.getId() + " carId=" + car.getId());

                if (depositAmount > 0) {
                    depositDAO.addDeposit(rentalId, depositAmount);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
