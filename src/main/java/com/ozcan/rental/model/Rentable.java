package com.ozcan.rental.model;

public interface Rentable {
    double calculatePrice(int hours, int days, int weeks, int months);

    String getType();
}
