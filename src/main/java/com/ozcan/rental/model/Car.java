package com.ozcan.rental.model;

public class Car implements Rentable {
    private int id;
    private String brand;
    private String model;
    private String plateNumber;
    private double dailyPrice;
    private boolean available;

    public Car(int id, String brand, String model, String plateNumber, double dailyPrice, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.plateNumber = plateNumber;
        this.dailyPrice = dailyPrice;
        this.available = available;
    }

    // Getter & Setter
    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getPlateNumber() { return plateNumber; }
    public double getDailyPrice() { return dailyPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public double calculatePrice(int hours, int days, int weeks, int months) {
        return dailyPrice * days + (dailyPrice / 24) * hours + dailyPrice * 7 * weeks + dailyPrice * 30 * months;
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public String toString() {
        return id + " | " + brand + " | " + model + " | " + plateNumber + " | " + dailyPrice + " | " + available;
    }

    public int getValue() {
        return 0;
    }
}
