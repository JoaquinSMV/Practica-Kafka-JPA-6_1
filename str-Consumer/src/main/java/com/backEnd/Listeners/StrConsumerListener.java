package com.backEnd.Listeners;

import com.backEnd.Services.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// Listener para recibir mensajes de Kafka
@Component
public class StrConsumerListener {

    // Inyectamos el servicio de mensajes
    @Autowired
    private MessageService messageService; // Inyectamos el servicio de mensajes

    // Esto hace que el listener escuche los mensajes de Kafka
    @KafkaListener(topics = "str-topic", groupId = "group-1")
    public void consume(String message) {
        //  Imprimimos por consola el mensaje recibido
        System.out.println("Mensaje recibido de Kafka: " + message);

        // Llamamos al servicio para guardar el mensaje en la base de datos
        messageService.saveMessage(message);
    }
}