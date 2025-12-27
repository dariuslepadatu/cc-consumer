package com.example.ccconsumer.controller;


import com.example.ccconsumer.dto.AuditEventResponseDTO;
import com.example.ccconsumer.service.TaskAuditQueryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    private final TaskAuditQueryService queryService;

    public AuditController(TaskAuditQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/tasks/{taskId}")
    public List<AuditEventResponseDTO> getTaskHistory(@PathVariable UUID taskId) {
        return queryService.getHistoryForTask(taskId);
    }
}