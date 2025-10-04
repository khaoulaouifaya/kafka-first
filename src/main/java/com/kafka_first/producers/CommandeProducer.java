package com.kafka_first.producers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CommandeProducer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "commandes";


    public void envoyerCommande(String message) {
        kafkaTemplate.send(TOPIC, message);
        System.out.println("✅ Commande envoyée : " + message);
    }
}

