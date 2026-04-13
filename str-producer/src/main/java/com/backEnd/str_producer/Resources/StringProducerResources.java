package com.backEnd.str_producer.Resources;

import com.backEnd.str_producer.Service.StringProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Controlador para enviar mensajes a Kafka mediante el topico str-topic mediante el metodo POST
@RestController
@RequestMapping("/producer")
public class StringProducerResources {

    //Inyeccion de dependencias
    @Autowired
    private StringProducerService stringProducerService;

    //Metodo POST para enviar mensajes a Kafka mediante el topico str-topic
    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody String message )
    {
        stringProducerService.sendMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

}

/*
En resumen, este controlador se encarga de enviar mensajes
a Kafka mediante el topico str-topic mediante el metodo POST
*/