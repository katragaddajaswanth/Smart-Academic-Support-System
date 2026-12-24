package com.prepwise.exception;

/**
 * Exception thrown when a client request fails domain or file validation.
 */
public class BadRequestException extends RuntimeException {

	public BadRequestException(String message) {
		super(message);
	}

	public BadRequestException(String message, Throwable cause) {
		super(message, cause);
	}
}
