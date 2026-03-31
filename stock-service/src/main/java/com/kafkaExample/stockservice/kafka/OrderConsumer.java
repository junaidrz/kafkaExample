package com.kafkaExample.stockservice.kafka;

import com.kafkaExample.baseDomain.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(
            topics = "${spring.kafka.topic.name}",
            groupId = "${spring.kafak.consumer.group-id}"
    )
    public void consume(OrderEvent event){
        LOGGER.info("Stock Service Processing order: {}", event);
        // save the order event into the database
    }
}
