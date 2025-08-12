package com.example.demo.profile;

import org.springframework.stereotype.Component;

@Component
public class Dog implements Animal {

	@Override
	public void makeSound() {
		System.out.println("Bhoo bhoo");
	}

}
