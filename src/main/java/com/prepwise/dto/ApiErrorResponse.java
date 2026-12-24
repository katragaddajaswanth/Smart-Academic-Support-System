package com.prepwise.dto;

import java.time.Instant;
import java.util.Map;

/**
 * Standard error response payload returned by {@code GlobalExceptionHandler}.
 */
public record ApiErrorResponse(
		Instant timestamp,
		int status,
		String error,
		String message,
		String path,
		Map<String, String> validationErrors
) {
}
