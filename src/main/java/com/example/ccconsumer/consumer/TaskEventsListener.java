package com.example.ccconsumer.consumer;


import com.example.ccconsumer.event.TaskEvent;
import com.example.ccconsumer.service.TaskAuditService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TaskEventsListener {

    private final TaskAuditService auditService;
    private final ObjectMapper objectMapper;

    public TaskEventsListener(TaskAuditService auditService, ObjectMapper objectMapper) {
        this.auditService = auditService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void onMessage(String payload) {
        try {
            TaskEvent event = objectMapper.readValue(payload, TaskEvent.class);
            System.out.println("=====> CONSUMED: type=" + event.getType() + " taskId=" + event.getTaskId());
            auditService.saveEvent(event);
            System.out.println("=====> SAVED audit in DB");
        } catch (Exception e) {
            System.out.println("=====> Failed to parse/save event payload: " + payload);
            e.printStackTrace();
        }
    }
}