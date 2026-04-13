package com.backEnd.str_producer.Service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

//Servicio para enviar mensajes a Kafka mediante el topico str-topic
@Service
@Slf4j
public class StringProducerService {

    //Inyeccion de dependencias
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    //Metodo para enviar mensajes a Kafka mediante el topico str-topic
    public Void sendMessage(String message)
        {
        kafkaTemplate.send("str-topic", message).whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Error al enviar un mensaje: {}", ex.getMessage());
            }
            log.info("Mensaje enviado con exito : {}", result.getProducerRecord().value());
            log.info("Particion {}, Offset {}", result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
        });
        return null;
        }

}

/* En resumen, este servicio se encarga de enviar mensajes a Kafka mediante el topico str-topic */
