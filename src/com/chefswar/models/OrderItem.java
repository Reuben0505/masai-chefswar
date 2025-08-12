package com.chefswar.models;

import com.chefswar.interfaces.Customizable;

public class OrderItem {
    private Customizable dish;
    public OrderItem(Customizable dish) { this.dish = dish; }
    public double getPrice() { return dish.getPrice(); }
    public String getDescription() { return dish.getDescription(); }
}
