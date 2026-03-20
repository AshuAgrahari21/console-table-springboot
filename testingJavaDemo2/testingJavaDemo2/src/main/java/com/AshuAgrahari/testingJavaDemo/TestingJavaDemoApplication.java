package com.AshuAgrahari.testingJavaDemo;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;
//@SpringBootApplication
public class TestingJavaDemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(TestingJavaDemoApplication.class, args);
		System.out.println("Welcome , please use the size of a table");
		Scanner sc=new Scanner(System.in);
		String size = sc.nextLine();

		ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("applicationContext");
		Table longtable= (Table) context.getBean("LongTable");
		Table shortTable= (Table) context.getBean("ShortTable");
		
		
		if(size.equals("long")) {
		    System.out.println(longtable.showDetails());
		} else {
		    System.out.println(shortTable.showDetails());
		}
		
	}

}
