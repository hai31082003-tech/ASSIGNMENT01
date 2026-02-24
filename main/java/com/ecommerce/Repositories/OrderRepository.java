package com.ecommerce.Repositories;

import com.ecommerce.Entities.Order;

import java.util.HashMap;
import java.util.Map;

public class OrderRepository {
    private Map<String, Order> orders = new HashMap<>();

    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    public Order findById(String id) {
        return orders.get(id);
    }
}
