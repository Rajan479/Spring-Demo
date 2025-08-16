package com.example.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.config.configFile;
import com.example.pojo.employee;

public class launch {

	public static void main(String[] args) {
// //   1. using xml
		
//		String config = "/com/example/config/applicationContext.xml";
//		ApplicationContext context = new ClassPathXmlApplicationContext(config);
//		employee e1 = (employee) context.getBean("emp1");
//		System.out.println(e1);
//		employee e2 = (employee) context.getBean("emp2");
//		System.out.println(e2);
		
// //   2. using java file		
		
//		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(configFile.class);
//		employee e3 = (employee) context.getBean("emp3");
//		System.out.println(e3);
		
// //   3. using Annotations	
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(configFile.class);
		employee e = context.getBean(employee.class);
		System.out.println(e);
	}
}