package com.ecommerce;

import com.ecommerce.Entities.OrderItem;
import com.ecommerce.Entities.Product;
import com.ecommerce.Repositories.OrderRepository;
import com.ecommerce.Repositories.ProductRepository;
import com.ecommerce.services.CreditCardPayment;
import com.ecommerce.Services.Impl.PaymentServiceImpl;
import com.ecommerce.Services.OrderService;
import com.ecommerce.Services.PaymentService;
import com.ecommerce.Services.PaymentStrategy;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Repositories
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();

        // Services
        PaymentService paymentService = new PaymentServiceImpl();
        OrderService orderService =
                new OrderService(productRepository, orderRepository, paymentService);

        // Products
        Product product1 = productRepository.findById("P001");
        Product product2 = productRepository.findById("P002");

        // Order Items
        OrderItem item1 = new OrderItem(product1, 1);
        OrderItem item2 = new OrderItem(product2, 2);

        // Strategy: Payment Method
        PaymentStrategy paymentStrategy =
                new CreditCardPayment(
                        "John Doe",
                        "1234567812345678"
                );

        // Place Order
        orderService.placeOrder(
                "ORD-001",
                List.of(item1, item2),
                paymentStrategy
        );

        System.out.println("\nOrder completed successfully!");
    }
}