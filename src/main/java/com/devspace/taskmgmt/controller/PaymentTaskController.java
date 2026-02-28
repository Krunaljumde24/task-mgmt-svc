/**
 * 
 */
package com.devspace.taskmgmt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devspace.taskmgmt.service.PaymentTaskService;

/**
 * 
 */
@RestController
@RequestMapping("/api/payment")
public class PaymentTaskController {

	private final PaymentTaskService paymentService;

	public PaymentTaskController(PaymentTaskService paymentService) {
		super();
		this.paymentService = paymentService;
	}

	@GetMapping(value = "/")
	public ResponseEntity<String> makePayment() {
		return ResponseEntity.ok(paymentService.processPayment());
	}
}
