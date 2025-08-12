package com.example.demo.payment;

public class PayPalPaymentGateway implements PaymentGateway {

	@Override
	public void doPayment(int amount) {
		System.out.println("Paying through PayPalPaymentGateway" + amount);
		System.out.println("Payment processing amount" + amount);

	}

}
