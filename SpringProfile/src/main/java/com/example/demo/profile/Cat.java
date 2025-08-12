package com.example.demo.profile;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Cat implements Animal {

	@Override
	public void makeSound() {
		
		System.out.println("Mau Mau");

	}

}
