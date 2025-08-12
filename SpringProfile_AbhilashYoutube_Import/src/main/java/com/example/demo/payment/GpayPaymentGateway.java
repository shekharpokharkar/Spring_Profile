package com.example.demo.payment;

public class GpayPaymentGateway implements PaymentGateway {

	@Override
	public void doPayment(int amount) {
		System.out.println("Paying through GPayPaymentGateway" + amount);
		System.out.println("Payment processing amount" + amount);
	}

}
