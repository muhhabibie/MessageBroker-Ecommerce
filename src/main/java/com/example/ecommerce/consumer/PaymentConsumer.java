package com.example.ecommerce.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Order;

@Service
public class PaymentConsumer {
    private static final Logger log = LoggerFactory.getLogger(PaymentConsumer.class);

    @RabbitListener(queues = "${rabbitmq.queue.payment}")
    public void receiveOrder(Order order) {
        log.info("Payment Service menerima order: {}", order.getOrderId());
        try {
            Thread.sleep(2000); // Simulasi proses
            log.info("Pembayaran berhasil untuk order: {}", order.getOrderId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}