package com.ecommerce.Repositories;

import com.ecommerce.Entities.Category;
import com.ecommerce.Entities.Product;

import java.util.HashMap;
import java.util.Map;

public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();

    public ProductRepository() {
        products.put("P001", new Product("P001","Laptop",999.99,50, Category.ELECTRONICS));
        products.put("P002", new Product("P002","T-Shirt",29.99,200,Category.CLOTHING));
        products.put("P003", new Product("P003","Coffee Beans",15.99,100,Category.FOOD));
    }

    public Product findById(String id) {
        return products.get(id);
    }
}
