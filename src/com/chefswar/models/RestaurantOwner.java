package com.chefswar.models;

import com.chefswar.enums.UserRole;

public class RestaurantOwner extends User{
    private Restaurant restaurant;

    public RestaurantOwner(String id, String name,Restaurant restaurant){
        super(id,name, UserRole.RESTAURANT_OWNER);
        this.restaurant = restaurant;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }
}
