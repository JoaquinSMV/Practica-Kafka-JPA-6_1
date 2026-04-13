package com.backEnd.str_producer.Config;


import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;

//Configuracion de KafkaAdmin para crear el topico str-topic
@Configuration
public class KafkaAdminConfig {

    //Configuracion de KafkaProperties para obtener la configuracion de bootstrap
    @Autowired
    private KafkaProperties kafkaProperties;

    //Configuracion de KafkaAdmin para crear el topico str-topic
    @Bean
    public KafkaAdmin KafkaAdmin()
    {
    var config = new HashMap<String, Object>(); //Configuracion de HashMap para obtener la configuracion de bootstrap
        config.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapServers());
    return new KafkaAdmin(config); //Retorna el objeto KafkaAdmin

    }


    //Configuracion de NewTopics para crear el topico str-topic con 2 particiones y 1 replica
    @Bean
    public KafkaAdmin.NewTopics topics()
    {

        return new KafkaAdmin.NewTopics(TopicBuilder.name("str-topic").partitions(2).replicas(1).build());

    }


}
