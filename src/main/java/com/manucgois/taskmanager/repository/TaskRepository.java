package com.manucgois.taskmanager.repository;

import com.manucgois.taskmanager.domain.entity.Task;
import com.manucgois.taskmanager.domain.enums.TaskPriority;
import com.manucgois.taskmanager.domain.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);


    @Query("SELECT t FROM Task t WHERE t.dueDate < :now AND t.status <> :status")
    List<Task> findOverdue(@Param("now")LocalDateTime now,
                           @Param("status") TaskStatus status);
}
