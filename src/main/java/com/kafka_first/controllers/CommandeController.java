package com.kafka_first.controllers;

import com.kafka_first.models.Commande;
import com.kafka_first.producers.CommandeProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeProducer producer;

    public CommandeController(CommandeProducer producer) {
        this.producer = producer;
    }

    @GetMapping("/creer")
    public String creerCommande() {
        String message = "Commande creer par khaoula";
        producer.envoyerCommande(message);
        return "Commande créée : " + message;
    }
}

