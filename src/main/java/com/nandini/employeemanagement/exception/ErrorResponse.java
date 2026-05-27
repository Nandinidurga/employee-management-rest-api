package com.nandini.employeemanagement.exception;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Getter;

/**
 * Standard error payload returned by the global exception handler.
 */
@Getter
@Builder
public class ErrorResponse {

	private final LocalDateTime timestamp;
	private final int status;
	private final String error;
	private final String message;
	private final String path;
	private final Map<String, String> validationErrors;
}
