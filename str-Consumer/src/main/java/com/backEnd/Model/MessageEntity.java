package com.backEnd.Model;

import jakarta.persistence.*;

// Entidad para representar un mensaje en la base de datos
@Entity
@Table(name = "messages") // Nombre de la tabla que se creará sola
public class MessageEntity {

    // Atributos de la entidad Message
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributo para almacenar el contenido del mensaje en formato texto
    @Column(columnDefinition = "TEXT")
    private String content;

    // Constructor
    public MessageEntity() {}

    // Se encarga de crear un mensaje con el contenido proporcionado
    public MessageEntity(String content) {
        this.content = content;
    }

    // Getters y Setters para los atributos de la entidad Message
    public Long getId() { return id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}