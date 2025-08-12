package com.example.demo.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("paypal")
public class PaypalPaymentGatewayConfiguration {

	@Bean
	public PayPalPaymentGateway paymentGateway() {
		return new PayPalPaymentGateway();
	}

}
