package com.chefswar.services;


import com.chefswar.models.Restaurant;
import java.util.List;

public class RestaurantService {
    private List<Restaurant> restaurants;
    public RestaurantService(List<Restaurant> restaurants) { this.restaurants = restaurants; }
    public List<Restaurant> getAllRestaurants() { return restaurants; }
}

