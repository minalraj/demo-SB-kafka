package com.poc.demo_SB_kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    @KafkaListener(topics = "sb_kafka_topic", groupId = "sb_kafka_group")
    public void listenToTopic(String receivedMessage){
        System.out.println("The message received is = " +receivedMessage);
    }
}

