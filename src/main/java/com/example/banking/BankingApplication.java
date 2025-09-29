package com.example.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankingApplication {

	static{
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded");
		}
		catch(ClassNotFoundException e){
			System.err.println("Driver not found");	
			e.printStackTrace();
	}
	}

	public static void main(String[] args) {
		SpringApplication.run(BankingApplication.class, args);
	}

}
