package com.example.ccconsumer.service;

import com.example.ccconsumer.event.TaskEvent;
import com.example.ccconsumer.model.TaskEventAudit;
import com.example.ccconsumer.repository.TaskEventAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskAuditService {

    private final TaskEventAuditRepository repo;

    public TaskAuditService(TaskEventAuditRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public void saveEvent(TaskEvent event) {
        TaskEventAudit audit = new TaskEventAudit();
        audit.setTaskId(event.getTaskId());
        audit.setProjectId(event.getProjectId());
        audit.setEventType(event.getType());
        audit.setStatus(event.getStatus());
        audit.setAssigneeId(event.getAssigneeId());
        audit.setOccurredAt(event.getOccurredAt());

        audit.setActorUserId(event.getActorUserId());
        audit.setActorUsername(event.getActorUsername());

        repo.save(audit);
    }
}