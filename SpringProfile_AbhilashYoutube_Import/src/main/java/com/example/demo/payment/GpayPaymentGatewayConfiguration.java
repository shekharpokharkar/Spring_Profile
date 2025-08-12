package com.example.demo.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("Gpay")
public class GpayPaymentGatewayConfiguration {

	@Bean
	public GpayPaymentGateway paymentGateway() {
		return new GpayPaymentGateway();
	}

}
