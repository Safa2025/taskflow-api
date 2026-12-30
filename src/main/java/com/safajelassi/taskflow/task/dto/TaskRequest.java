package com.safajelassi.taskflow.task.dto;

import com.safajelassi.taskflow.task.TaskPriority;
import com.safajelassi.taskflow.task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record TaskRequest(
        @NotBlank @Size(max = 120) String title,
        @Size(max = 1000) String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate) {
}
