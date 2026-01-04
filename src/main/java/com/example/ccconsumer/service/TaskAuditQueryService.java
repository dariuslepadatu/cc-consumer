package com.example.ccconsumer.service;

import com.example.ccconsumer.dto.AuditEventResponseDTO;
import com.example.ccconsumer.model.TaskEventAudit;
import com.example.ccconsumer.repository.TaskEventAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class TaskAuditQueryService {

    private final TaskEventAuditRepository repo;

    public TaskAuditQueryService(TaskEventAuditRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<AuditEventResponseDTO> getHistoryForTask(UUID taskId) {
        return repo.findByTaskIdOrderByOccurredAtAsc(taskId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private AuditEventResponseDTO toDto(TaskEventAudit e) {
        AuditEventResponseDTO dto = new AuditEventResponseDTO();
        dto.setId(e.getId());
        dto.setTaskId(e.getTaskId());
        dto.setProjectId(e.getProjectId());
        dto.setEventType(e.getEventType());
        dto.setStatus(e.getStatus());
        dto.setAssigneeId(e.getAssigneeId());
        dto.setOccurredAt(e.getOccurredAt());
        dto.setActorUserId(e.getActorUserId());
        dto.setActorUsername(e.getActorUsername());


        return dto;
    }
}
