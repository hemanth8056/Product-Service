package com.example.Producat_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@AutoConfiguration
public class ProducatServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProducatServiceApplication.class, args);

		System.out.println("started product service: ");
	}

}
