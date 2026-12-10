package com.dharaneesh.taskapi.exception;

import java.time.Instant;
import java.util.Map;

/**
 * Error body returned by the API. fieldErrors is empty unless validation failed.
 */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
}
