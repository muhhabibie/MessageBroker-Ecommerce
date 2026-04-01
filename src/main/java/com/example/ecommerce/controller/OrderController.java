package com.example.ecommerce.controller;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.producer.OrderProducer;

@RestController
@RequestMapping("/api")
public class OrderController {
    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/order")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest request) {
        Order order = new Order(
            UUID.randomUUID().toString(),
            request.getCustomerName(),
            request.getProductName(),
            request.getQuantity(),
            request.getPrice()
        );
        orderProducer.sendOrder(order);
        return ResponseEntity.ok("Order berhasil dibuat dengan ID: " + order.getOrderId());
    }

    public static class OrderRequest {
        private String customerName;
        private String productName;
        private int quantity;
        private BigDecimal price;

        // Getter & Setter
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public String getProductName() { return productName; }
        public void setProductName(String productName) { this.productName = productName; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
    }
}