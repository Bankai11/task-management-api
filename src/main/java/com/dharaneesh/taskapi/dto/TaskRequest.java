package com.dharaneesh.taskapi.dto;

import com.dharaneesh.taskapi.model.TaskPriority;
import com.dharaneesh.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Body for creating or fully updating a task.
 * Status and priority are optional; they default to TODO and MEDIUM on create.
 */
public record TaskRequest(
        @NotBlank(message = "title is required")
        @Size(max = 150, message = "title must be at most 150 characters")
        String title,

        @Size(max = 2000, message = "description must be at most 2000 characters")
        String description,

        TaskStatus status,

        TaskPriority priority,

        LocalDate dueDate
) {
}
