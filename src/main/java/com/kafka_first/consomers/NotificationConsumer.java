package com.kafka_first.consomers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "commandes", groupId = "notification-group")
    public void envoyerNotification(String message) {
        System.out.println("📧 Email envoyé au client pour : " + message);
    }
}

