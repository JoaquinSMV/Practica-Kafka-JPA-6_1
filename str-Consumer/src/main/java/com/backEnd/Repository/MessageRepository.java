package com.backEnd.Repository;

import com.backEnd.Model.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repositorio para interactuar con la base de datos de mensajes de Kafka
@Repository
public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
}