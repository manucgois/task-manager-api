package com.manucgois.taskmanager.dto.request;

import com.manucgois.taskmanager.domain.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;


public record UpdateTaskStatusRequest(

        @NotNull(message = "O status é obrigatório")
        TaskStatus status
) {
}
