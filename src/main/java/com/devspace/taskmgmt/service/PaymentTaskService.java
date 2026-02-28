/**
 * 
 */
package com.devspace.taskmgmt.service;

import java.util.Random;

import org.springframework.stereotype.Component;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

/**
 * 
 */
@Component
public class PaymentTaskService {

	private Random random = new Random();

	@CircuitBreaker(name = "paymentTaskService", fallbackMethod = "paymentFallback")
	public String processPayment() {

		if (random.nextBoolean()) {
			throw new RuntimeException("Payment service failed!");
		}

		return "Payment processed successfully";
	}

	public String paymentFallback(Exception ex) {
		return "Payment service is currently unavailable, please try again later : " + ex.getMessage();
	}

}
