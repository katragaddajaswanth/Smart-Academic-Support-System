package com.prepwise.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Basic application health endpoint to verify backend startup.
 */
@RestController
@RequestMapping("/api/health")
public class HealthController {

	private final String applicationName;

	public HealthController(@Value("${spring.application.name:prepwise}") String applicationName) {
		this.applicationName = applicationName;
	}

	@GetMapping
	public ResponseEntity<Map<String, String>> health() {
		return ResponseEntity.ok(Map.of(
				"status", "UP",
				"application", applicationName
		));
	}
}
