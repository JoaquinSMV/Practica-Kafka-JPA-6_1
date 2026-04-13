package com.backEnd.Config;

import lombok.extern.log4j.Log4j2;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.RecordInterceptor;

import java.util.HashMap;

//Configuracion de Kafka para consumir mensajes de String
@Log4j2
@Configuration
public class StringConsumerConfig {

    //Se inyecta la configuracion de Kafka
    @Autowired
    private KafkaProperties kafkaProperties;

    //Se encarga de crear el consumidor
    @Bean
    public ConsumerFactory<String, String> consumerFactory()
    {
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG,kafkaProperties.getBootstrapServers());
        configs.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configs.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
        return new DefaultKafkaConsumerFactory<>(configs);
    }


    //Se encarga de escuchar todos los topicos
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> validMessageContainerFactory(ConsumerFactory<String , String> consumerFactory)
    {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, String>();
        factory.setConsumerFactory(consumerFactory);
        factory.setRecordInterceptor(validMessage());
        return factory;
    }

    //Se encarga de validar que el mensaje contenga la palabra Hola
    private RecordInterceptor<String, String> validMessage()
    {
        return (record, consumer) ->
        {
            if(record.value().contains("Hola"))
            {
                log.info("Contiene la palabra Hola :)");
                return record;
            }
            return record;
        };
    }
}
