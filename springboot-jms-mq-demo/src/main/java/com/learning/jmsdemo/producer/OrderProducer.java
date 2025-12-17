package com.learning.jmsdemo.producer;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import com.learning.jmsdemo.model.Order;

@Component
public class OrderProducer {

    private final JmsTemplate jmsTemplate;

    public OrderProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendOrder(Order order) {
        jmsTemplate.convertAndSend("ORDER.QUEUE", order);
    }
}

