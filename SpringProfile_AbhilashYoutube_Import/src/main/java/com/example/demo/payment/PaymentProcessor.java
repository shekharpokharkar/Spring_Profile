package com.example.demo.payment;

import org.springframework.stereotype.Component;

@Component
public class PaymentProcessor {

	
	private PaymentGateway gatway;

	public PaymentProcessor(PaymentGateway gatway) {
		this.gatway = gatway;
	}

	public void doPayment(int amount) {
		gatway.doPayment(amount);
	}
}
