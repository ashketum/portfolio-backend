package com.example.portfolio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;

@SpringBootApplication
public class PortfolioApplication {

	public static void main(String[] args) {

		SpringApplication.run(PortfolioApplication.class, args);
	}
}