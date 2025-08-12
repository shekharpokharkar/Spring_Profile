package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.payment.PaymentGateway;
import com.example.demo.payment.PaymentProcessor;

@SpringBootApplication
public class SpringProfileAbhilashYoutubeApplication implements CommandLineRunner {

	@Autowired
	private PaymentProcessor processor;

	public static void main(String[] args) {
		SpringApplication.run(SpringProfileAbhilashYoutubeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		processor.doPayment(1000);
	}

}
