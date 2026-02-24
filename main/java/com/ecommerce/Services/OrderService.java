package com.ecommerce.Services;


import com.ecommerce.Entities.Order;
import com.ecommerce.Entities.OrderItem;
import com.ecommerce.Entities.Product;
import com.ecommerce.Repositories.OrderRepository;
import com.ecommerce.Repositories.ProductRepository;
import com.ecommerce.Services.PaymentService;
import com.ecommerce.Services.PaymentStrategy;

import java.util.List;

public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final PaymentService paymentService;

    public OrderService(ProductRepository productRepository,
                        OrderRepository orderRepository,
                        PaymentService paymentService) {

        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
    }

    public void placeOrder(String orderId,
                           List<OrderItem> items,
                           PaymentStrategy strategy) {

        for (OrderItem item : items) {
            Product product = productRepository.findById(item.getProduct().getId());
            product.reduceStock(item.getQuantity());
        }

        Order order = new Order(orderId, items);
        orderRepository.save(order);

        paymentService.processPayment(order.getTotal(), strategy);
    }
}
