package com.example.ccconsumer.repository;

import com.example.ccconsumer.model.TaskEventAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskEventAuditRepository extends JpaRepository<TaskEventAudit, UUID> {
    List<TaskEventAudit> findByTaskIdOrderByOccurredAtAsc(UUID taskId);
}