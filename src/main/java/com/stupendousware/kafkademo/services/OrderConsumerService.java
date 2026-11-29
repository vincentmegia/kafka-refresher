package com.stupendousware.kafkademo.services;

import com.stupendousware.kafkademo.events.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {
    @KafkaListener(topics = "orders-topic-dev", groupId="stupendousware-services")
    public void handlerOrder(String event) {
        System.out.println("order has been received: " + event);
    }

}
