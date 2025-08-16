package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.pojo.employee;

@Configuration
@ComponentScan("com.example.pojo")
public class configFile {
	
// // 1. using java	
	
//	@Bean
//	 public employee emp3() {
//		 employee e3 = new employee(1, "def", "def@gmail.com", 12000);
//		 return e3;
//	 }
	
}