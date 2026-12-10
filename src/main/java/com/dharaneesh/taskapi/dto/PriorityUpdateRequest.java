package com.dharaneesh.taskapi.dto;

import com.dharaneesh.taskapi.model.TaskPriority;
import jakarta.validation.constraints.NotNull;

public record PriorityUpdateRequest(
        @NotNull(message = "priority is required")
        TaskPriority priority
) {
}
