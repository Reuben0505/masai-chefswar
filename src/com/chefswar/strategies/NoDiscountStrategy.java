package com.chefswar.strategies;

import com.chefswar.interfaces.DiscountStrategy;

public class NoDiscountStrategy implements DiscountStrategy {
    public double applyDiscount(double price) { return price; }
}