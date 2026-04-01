package com.example.ecommerce.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Order;

@Service
public class OrderProducer {
    private static final Logger log = LoggerFactory.getLogger(OrderProducer.class);
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange}")
    private String orderExchange;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(Order order) {
        log.info("Mengirim order ke RabbitMQ: {}", order.getOrderId());
        // Karena Fanout, routing key bisa dikosongkan ""
        rabbitTemplate.convertAndSend(orderExchange, "", order);
        log.info("Order berhasil dikirim: {}", order);
    }
}