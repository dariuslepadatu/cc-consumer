package com.example.ccconsumer.dto;

import com.example.ccconsumer.event.TaskEventType;
import com.example.ccconsumer.model.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public class AuditEventResponseDTO {
    private UUID id;
    private UUID taskId;
    private UUID projectId;
    private TaskEventType eventType;
    private TaskStatus status;
    private UUID assigneeId;
    private Instant occurredAt;

    private UUID actorUserId;
    private String actorUsername;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTaskId() { return taskId; }
    public void setTaskId(UUID taskId) { this.taskId = taskId; }

    public UUID getProjectId() { return projectId; }
    public void setProjectId(UUID projectId) { this.projectId = projectId; }

    public TaskEventType getEventType() { return eventType; }
    public void setEventType(TaskEventType eventType) { this.eventType = eventType; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public UUID getAssigneeId() { return assigneeId; }
    public void setAssigneeId(UUID assigneeId) { this.assigneeId = assigneeId; }

    public Instant getOccurredAt() { return occurredAt; }
    public void setOccurredAt(Instant occurredAt) { this.occurredAt = occurredAt; }

    public UUID getActorUserId() { return actorUserId; }
    public void setActorUserId(UUID actorUserId) { this.actorUserId = actorUserId; }

    public String getActorUsername() { return actorUsername; }
    public void setActorUsername(String actorUsername) { this.actorUsername = actorUsername; }
}