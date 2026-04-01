package com.example.ecommerce.consumer;

import com.example.ecommerce.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    private static final Logger log = LoggerFactory.getLogger(InventoryConsumer.class);

    // Listener untuk inventory queue
    @RabbitListener(queues = "${rabbitmq.queue.inventory}")
    public void receiveOrder(Order order) {
        log.info("Inventory Service menerima order: {}", order.getOrderId());

        // Simulasi update stok
        updateInventory(order);
    }

    // Method untuk update inventory
    private void updateInventory(Order order) {
        log.info("Mengupdate inventory untuk order: {}", order.getOrderId());
        log.info("Produk: {}", order.getProductName());
        log.info("Quantity: {}", order.getQuantity());

        // Simulasi delay (1.5 detik)
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Inventory update interrupted", e);
        }

        log.info("Stok berhasil dikurangi untuk produk: {}", order.getProductName());
        log.info("Order {} selesai diproses oleh Inventory Service", order.getOrderId());
    }
}