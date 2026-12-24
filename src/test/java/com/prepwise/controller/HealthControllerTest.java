package com.prepwise.controller;

import com.prepwise.exception.BadRequestException;
import com.prepwise.exception.GlobalExceptionHandler;
import com.prepwise.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class HealthControllerTest {

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders
				.standaloneSetup(new HealthController("prepwise"), new ExceptionTestController())
				.setControllerAdvice(new GlobalExceptionHandler())
				.build();
	}

	@Test
	void healthEndpointReturnsUp() throws Exception {
		mockMvc.perform(get("/api/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("UP"))
				.andExpect(jsonPath("$.application").value("prepwise"));
	}

	@Test
	void notFoundExceptionReturns404ErrorPayload() throws Exception {
		mockMvc.perform(get("/test/not-found"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.status").value(404))
				.andExpect(jsonPath("$.message").value("Sample resource missing"))
				.andExpect(jsonPath("$.path").value("/test/not-found"));
	}

	@Test
	void badRequestExceptionReturns400ErrorPayload() throws Exception {
		mockMvc.perform(get("/test/bad-request"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value(400))
				.andExpect(jsonPath("$.message").value("Invalid request payload"))
				.andExpect(jsonPath("$.path").value("/test/bad-request"));
	}

	@RestController
	private static class ExceptionTestController {

		@GetMapping("/test/not-found")
		void triggerNotFound() {
			throw new ResourceNotFoundException("Sample resource missing");
		}

		@GetMapping("/test/bad-request")
		void triggerBadRequest() {
			throw new BadRequestException("Invalid request payload");
		}
	}
}
