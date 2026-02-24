package com.ecommerce.Entities;

import java.util.List;

public class Order {
    private final String id;
    private final List<OrderItem> items;
    private final double total;

    public Order(String id, List<OrderItem> items) {
        this.id = id;
        this.items = items;
        this.total = calculateTotal();
    }

    private double calculateTotal() {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public String getId() { return id; }
    public double getTotal() { return total; }
    public List<OrderItem> getItems() { return items; }
}
