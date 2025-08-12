package com.chefswar.models;

import com.chefswar.interfaces.PriceObserver;
import com.chefswar.interfaces.PriceSubject;
import java.util.*;

public class Restaurant implements PriceSubject, PriceObserver {
    private String name;
    private boolean blocked = false;
    private Map<String, Dish> menu = new HashMap<>();
    private List<PriceObserver> observers = new ArrayList<>();
    private double revenue = 0;
    public String getName() {
        return name;
    }

    public Restaurant(String name) { this.name = name; }

    public void addDish(Dish dish) {
        menu.put(dish.getName(), dish);
        if (menu.size() < 5) blocked = true;
        else blocked = false;
    }

    public void updateDishPrice(String name, double newPrice) {
        if (menu.containsKey(name)) {
            double oldPrice = menu.get(name).getPrice();
            double dropPercent = ((oldPrice - newPrice) / oldPrice) * 100;
            menu.get(name).updatePrice(newPrice);
            if (dropPercent > 15) notifyObservers(name, newPrice);
        }
    }

    public Map<String, Dish> getMenu() { return menu; }
    public boolean isBlocked() { return blocked; }
    public void addRevenue(double amount) { revenue += amount; }
    public double getRevenue() { return revenue; }

    public void registerObserver(PriceObserver observer) { observers.add(observer); }
    public void removeObserver(PriceObserver observer) { observers.remove(observer); }
    public void notifyObservers(String dishName, double newPrice) {
        observers.forEach(o -> o.updatePrice(dishName, newPrice * 0.95));
    }


    public void updatePrice(String dishName, double newPrice) {
        if (menu.containsKey(dishName)) {
            menu.get(dishName).updatePrice(newPrice);
        }
    }
}
