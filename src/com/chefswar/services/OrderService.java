package com.chefswar.services;

import com.chefswar.models.Customer;
import com.chefswar.models.Order;

public class OrderService {
    public void placeOrder(Customer customer, Order order) {
        customer.addOrder(order);
    }
}
