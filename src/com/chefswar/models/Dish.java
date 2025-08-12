package com.chefswar.models;

import com.chefswar.interfaces.Customizable;

public class Dish implements Customizable {
    protected String name;
    protected double price;
    protected double ratingSum = 0;
    protected int ratingCount = 0;

    public Dish(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void updatePrice(double price) {
        this.price = price;
    }

    public void addRating(int rating) {
        ratingSum += rating;
        ratingCount++;
    }

    public double getAverageRating() {
        return ratingCount == 0 ? 0 : ratingSum / ratingCount;
    }

    public double getPrice() { return price; }
    public String getDescription() { return name; }
    public String getName() { return name; }
}
