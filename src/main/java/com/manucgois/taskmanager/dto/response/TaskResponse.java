package com.manucgois.taskmanager.dto.response;

import com.manucgois.taskmanager.domain.entity.Task;
import com.manucgois.taskmanager.domain.enums.TaskPriority;
import com.manucgois.taskmanager.domain.enums.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskPriority priority,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime dueDate,
        LocalDateTime completedAt,
        Long userId
) {

    public static TaskResponse from(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getDueDate(),
                task.getCompletedAt(),
                task.getUser().getId()
        );
    }
}
