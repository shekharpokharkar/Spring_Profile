package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.profile.Animal;
import com.example.demo.profile.myapplication.MyApplication;

@SpringBootApplication
public class SpringProfileApplication implements CommandLineRunner {

	@Autowired
	private Animal animal;

	@Autowired
	private MyApplication myApplication;
	
	@Value("${mycompany.name}")
	private String companyName;

	public static void main(String[] args) {
		SpringApplication.run(SpringProfileApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		animal.makeSound();
		System.out.println("****************");
		System.out.println(myApplication);
		
		System.out.println("*****************");
		System.out.println("companyName"+companyName);

	}

}
