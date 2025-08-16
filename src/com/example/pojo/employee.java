package com.example.pojo;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class employee implements Serializable{
	
	@Value("1")
	private int id;
	
	@Value("Rajan")
	private String name;
	
	@Value("rajan@gmail.com")
	private String email;
	
	@Value("12000")
	private int salary;
	
	public employee() {
		// TODO Auto-generated constructor stub
	}

	public employee(int id, String name, String email, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return id + " " + name + " " + email + " " + salary;
	}
}
