package com.example.demo.profile.myapplication;

import lombok.Data;

@Data
public class MyApplication {

	private String url;
	private String userName;
	private String password;

	public MyApplication(String url, String userName, String password) {
		this.url = url;
		this.userName = userName;
		this.password = password;
	}

}
