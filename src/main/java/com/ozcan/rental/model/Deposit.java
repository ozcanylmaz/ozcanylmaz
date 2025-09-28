package com.ozcan.rental.model;

import java.time.LocalDate;

public class Deposit {
    private int id;
    private int rentalId;
    private double amount;
    private LocalDate paidDate;

    public Deposit(int id, int rentalId, double amount, LocalDate paidDate) {
        this.id = id;
        this.rentalId = rentalId;
        this.amount = amount;
        this.paidDate = paidDate;
    }

    // Getter & Setter
    public int getId() { return id; }
    public int getRentalId() { return rentalId; }
    public double getAmount() { return amount; }
    public LocalDate getPaidDate() { return paidDate; }

    @Override
    public String toString() {
        return id + " | rentalId=" + rentalId + " | amount=" + amount + " | paidDate=" + paidDate;
    }
}
