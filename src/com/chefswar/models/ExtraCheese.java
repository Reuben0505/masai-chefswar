package com.chefswar.models;

import com.chefswar.interfaces.Customizable;

public class ExtraCheese extends AddOnDecorator {
    public ExtraCheese(Customizable dish) {
        super(dish);
    }
    public double getPrice(){
        return dish.getPrice() + 20;
    }
    public String getDescription() { return dish.getDescription() + " + Extra Cheese"; }
}
