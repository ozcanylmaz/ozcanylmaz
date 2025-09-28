package com.ozcan.rental.model;

import java.time.LocalDate;

public class Rental {
    private int id;
    private int userId;
    private int vehicleId;       // Car, Motorcycle, Helicopter ID
    private String vehicleType;  // "Car", "Motorcycle", "Helicopter"
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private double totalPrice;

    public Rental(int id, int userId, int vehicleId, String vehicleType, LocalDate rentalDate, LocalDate returnDate, double totalPrice) {
        this.id = id;
        this.userId = userId;
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.totalPrice = totalPrice;
    }

    // Getter & Setter
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getVehicleId() { return vehicleId; }
    public String getVehicleType() { return vehicleType; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return id + " | userId=" + userId + " | vehicleId=" + vehicleId + " | type=" + vehicleType +
                " | rentalDate=" + rentalDate + " | returnDate=" + returnDate + " | totalPrice=" + totalPrice;
    }
}
