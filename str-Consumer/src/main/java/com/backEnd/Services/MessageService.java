package com.backEnd.Services;

import com.backEnd.Model.MessageEntity;
import com.backEnd.Repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Servicio para guardar mensajes en la base de datos
@Service
public class MessageService {

    // Inyectamos el repositorio de mensajes para guardar en la base de datos
    @Autowired
    private MessageRepository repository;

    // Y guardamos el mensaje en la base de datos 1 vez
    public void saveMessage(String message) {
        System.out.println("Guardando en BD: " + message);
        repository.save(new MessageEntity(message));
    }
}
