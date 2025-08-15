package com.sendtrust.backend.listeners;

import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class strConsumerListener {

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}),
            containerFactory = "validMessageContainerFactory")
    public void listener1(String message) {
        // Aquí puedes procesar el mensaje recibido
        log.info("LISTENER1 ::: Procesando mensaje en el consumidor: {}", message);
    }

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}),
            containerFactory = "validMessageContainerFactory")
    public void listener2(String message) {
        // Aquí puedes procesar el mensaje recibido
        log.info("LISTENER2 ::: Procesando mensaje en el consumidor: {}", message);
    }

    @KafkaListener(groupId = "group-2", topics = "str-topic", containerFactory = "validMessageContainerFactory")
    public void listener3(String message) {
        // Aquí puedes procesar el mensaje recibido
        log.info("LISTENER3 ::: Procesando mensaje en el consumidor: {}", message);
    }
}
