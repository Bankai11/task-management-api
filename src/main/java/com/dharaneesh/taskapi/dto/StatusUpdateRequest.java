package com.dharaneesh.taskapi.dto;

import com.dharaneesh.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(
        @NotNull(message = "status is required")
        TaskStatus status
) {
}
