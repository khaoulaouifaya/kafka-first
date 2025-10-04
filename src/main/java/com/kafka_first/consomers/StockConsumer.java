package com.kafka_first.consomers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StockConsumer {

    @KafkaListener(topics = "commandes", groupId = "stock-group")
    public void traiterCommande(String message) {
        System.out.println("📦 Stock mis à jour suite à la commande : " + message);
    }
}
