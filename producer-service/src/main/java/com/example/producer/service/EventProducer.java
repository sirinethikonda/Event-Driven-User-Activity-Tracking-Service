package com.example.producer.service;

import com.example.producer.config.RabbitMQConfig;
import com.example.producer.dto.UserActivityEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publishEvent(UserActivityEvent event) {
        log.info("Publishing event: {}", event);
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                event
        );
        log.info("Event published successfully");
    }
}
