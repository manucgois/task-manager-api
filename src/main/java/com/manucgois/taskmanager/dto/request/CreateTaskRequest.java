package com.manucgois.taskmanager.dto.request;

import com.manucgois.taskmanager.domain.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateTaskRequest(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String title,

        @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
        String description,

        @NotNull(message = "A prioridade é obrigatória")
        TaskPriority priority,

        @NotNull(message = "A data limite é obrigatória")
        LocalDateTime dueDate,

        @NotNull(message = "O usuário é obritagório")
        Long userId

) {
}
