package com.example.ccconsumer.consumer;

import com.example.ccconsumer.event.TaskEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TaskEventsListener {

    @KafkaListener(
            topics = "${app.kafka.topic}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onMessage(TaskEvent event) {
        System.out.println("----------------> Received event: " + event);
        // to do: salvare audit, trimițere notificari etc.
    }
}