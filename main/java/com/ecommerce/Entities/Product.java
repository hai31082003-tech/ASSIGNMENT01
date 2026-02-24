package com.ecommerce.Entities;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private int stock;
    private final Category category;

    public Product(String id, String name, double price, int stock, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getId() { return id; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int quantity) {
        if (stock < quantity) {
            throw new IllegalArgumentException("Not enough stock");
        }
        stock -= quantity;
    }
}
