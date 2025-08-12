package com.example.demo.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = { GpayPaymentGatewayConfiguration.class,
		PaypalPaymentGatewayConfiguration.class })
public class AppConfig {
	
	
	@Bean
	public PaymentProcessor paymentProcessor(PaymentGateway gatway)
	{
		return new PaymentProcessor(gatway);
	}

}
