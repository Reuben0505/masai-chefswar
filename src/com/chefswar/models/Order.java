package com.chefswar.models;

import com.chefswar.enums.OrderStatus;
import com.chefswar.interfaces.DiscountStrategy;
import java.util.List;

import static java.lang.Long.sum;

public class Order {
    private List<OrderItem> items;
    private OrderStatus status;
    private DiscountStrategy discountStrategy;

    public Order(List<OrderItem> items, DiscountStrategy discountStrategy) {
        this.items = items;
        this.discountStrategy = discountStrategy;
        this.status = OrderStatus.PLACED;
    }

    public double calculateTotal() {
        double subtotal = items.stream().mapToDouble(OrderItem::getPrice).sum();
        subtotal = discountStrategy.applyDiscount(subtotal);
        subtotal += subtotal * 0.05;
        return subtotal;
    }

    public List<OrderItem> getItems() { return items; }
}
