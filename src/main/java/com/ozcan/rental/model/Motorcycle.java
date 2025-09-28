package com.ozcan.rental.model;

public class Motorcycle implements Rentable {
    private int id;
    private String brand;
    private String model;
    private String plateNumber;
    private double hourlyPrice;
    private boolean available;

    public Motorcycle(int id, String brand, String model, String plateNumber, double hourlyPrice, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.plateNumber = plateNumber;
        this.hourlyPrice = hourlyPrice;
        this.available = available;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getPlateNumber() { return plateNumber; }
    public double getHourlyPrice() { return hourlyPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public double calculatePrice(int hours, int days, int weeks, int months) {
        return hourlyPrice * hours + hourlyPrice * 24 * days + hourlyPrice * 24 * 7 * weeks + hourlyPrice * 24 * 30 * months;
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }

    @Override
    public String toString() {
        return id + " | " + brand + " | " + model + " | " + plateNumber + " | " + hourlyPrice + " | " + available;
    }
}
