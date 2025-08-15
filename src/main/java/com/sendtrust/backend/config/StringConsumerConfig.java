package com.sendtrust.backend.config;

import lombok.extern.log4j.Log4j2;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.RecordInterceptor;

import java.util.HashMap;

@Log4j2
@Configuration
public class StringConsumerConfig {

    @Autowired
    private KafkaProperties kafkaProperties; // Inyecta las propiedades de Kafka desde application.yml

    @Bean
    public ConsumerFactory<String, String> consumerFactory() {
        // Define la configuración del consumidor Kafka, como los servidores, deserializadores, etc.
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapServers());
        configs.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configs.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return new DefaultKafkaConsumerFactory<>(configs); // Crea una fábrica de consumidores
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> validMessageContainerFactory(ConsumerFactory<String, String> consumerFactory) {
        // KafkaListenerContainerFactory es el componente usado para recibir mensajes de Kafka
        // Usa la configuración definida en consumerFactory
        var factory = new ConcurrentKafkaListenerContainerFactory<String, String>();
        factory.setConsumerFactory(consumerFactory);
        factory.setRecordInterceptor(validMessage()); // Interceptor para validar mensajes
        return factory;
    }

    private RecordInterceptor<String, String> validMessage() {
        return (record, consumer) -> {
            // Interceptor para validar el mensaje recibido
            if (record.value() != null && record.value().contains("Suscribete")) {
                log.warn("Contiene la palabra prohibida 'Suscribete': {}", record.value());
                return record;
            }
            return record; // Devuelve el mensaje si es válido
        };
    }
}
