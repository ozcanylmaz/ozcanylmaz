package com.ozcan.rental.model;

public class Helicopter implements Rentable {
    private int id;
    private String model;
    private double hourlyPrice;
    private boolean available;

    public Helicopter(int id, String model, double hourlyPrice, boolean available) {
        this.id = id;
        this.model = model;
        this.hourlyPrice = hourlyPrice;
        this.available = available;
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public double getHourlyPrice() { return hourlyPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public double calculatePrice(int hours, int days, int weeks, int months) {
        return hourlyPrice * hours + hourlyPrice * 24 * days + hourlyPrice * 24 * 7 * weeks + hourlyPrice * 24 * 30 * months;
    }

    @Override
    public String getType() {
        return "Helicopter";
    }

    @Override
    public String toString() {
        return id + " | " + model + " | " + hourlyPrice + " | " + available;
    }
}
