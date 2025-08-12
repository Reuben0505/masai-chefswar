package com.chefswar.strategies;

import com.chefswar.interfaces.DiscountStrategy;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private double percent;
    public PercentageDiscountStrategy(double percent) { this.percent = percent; }
    public double applyDiscount(double price) { return price - (price * percent / 100); }
}
