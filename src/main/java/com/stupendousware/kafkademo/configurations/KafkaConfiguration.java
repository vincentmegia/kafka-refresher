package com.stupendousware.kafkademo.configurations;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class KafkaConfiguration {
    @Value("${spring.kafka.topic.orders}")
    private String ORDERS_TOPIC;

    @Bean
    public NewTopic ordersTopic() {
        System.out.println("loading topic" + ORDERS_TOPIC);
        return new NewTopic("orders-topic-dev", 3, (short) 1);
    }
}
