package com.backEnd.str_producer.Config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;

//Configuracion de KafkaTemplate para enviar mensajes a Kafka mediante el topico str-topic
@Configuration
public class StringProducerFactoryConfig
{

    //Configuracion de KafkaProperties para obtener la configuracion de bootstrap
    @Autowired
    private KafkaProperties kafkaProperties;

    //Configuracion de ProducerFactory para enviar mensajes a Kafka mediante el topico str-topic
    @Bean
    public ProducerFactory <String, String> producerFactory()
    {
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG,kafkaProperties.getBootstrapServers());
        configs.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configs.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,StringSerializer.class);
        return new DefaultKafkaProducerFactory<>(configs);
    }

    //Configuracion de KafkaTemplate para enviar mensajes a Kafka mediante el topico str-topic
    @Bean
    public KafkaTemplate <String, String> kafkaTemplate()
    {
        return new KafkaTemplate<>(producerFactory());
    }

}
