package com.learning.jmsdemo.consumer;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.learning.jmsdemo.model.Order;

@Component
public class OrderConsumer {

    @JmsListener(destination = "ORDER.QUEUE")
    public void receiveOrder(Order order) {
        System.out.println(
            "📥 Order received: " +
            order.getOrderId() + ", " +
            order.getItem() + ", Qty=" +
            order.getQuantity()
        );
    }
}
