package com.chefswar.utils;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
    private static final AtomicInteger customerCounter = new AtomicInteger(1);
    private static final AtomicInteger restaurantCounter = new AtomicInteger(1);
    private static final AtomicInteger orderCounter = new AtomicInteger(1);

    public static String generateCustomerId() {
        return "C" + customerCounter.getAndIncrement();
    }

    public static String generateRestaurantId() {
        return "R" + restaurantCounter.getAndIncrement();
    }

    public static String generateOrderId() {
        return "O" + orderCounter.getAndIncrement();
    }
}
