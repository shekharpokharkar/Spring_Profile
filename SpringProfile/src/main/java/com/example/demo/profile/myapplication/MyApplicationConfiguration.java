package com.example.demo.profile.myapplication;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:MyApplication.properties")
public class MyApplicationConfiguration {

	@Value("${MyApplication.url}")
	private String url;
	
	@Value("${MyApplication.username}")
	private String userName;
	
	@Value("${MyApplication.password}")
	private String password;

	@Bean
	public MyApplication myapplication()
	{
		MyApplication myapplication=new MyApplication(url,userName,password);
		return myapplication;
	}

}
