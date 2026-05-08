package com.mycompany.petstore;

public class Food extends Supplies {

    private String expiryDate;
    private double calories;

    public Food() {
    }

    public Food(String id, String name, double price, String category, String brand, String expiryDate, double calories) {
        super(id, name, price, category, brand);
        this.expiryDate = expiryDate;
        this.calories = calories;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    @Override
    public String toString() {
        return super.toString() + " | Food{ ExpiryDate=" + expiryDate + ", Calories=" + calories + " }";
    }
}