package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	
	private static List<Student> studentList ;

	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("*********** Welcome ************");
		
		studentList = new ArrayList<>();
		
		// read input from the terminal
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student name...");
		String name = sc.next();
		System.out.println("You have entered the student name as : "+name);
		
		
		System.out.println("Enter Student age...");
		int age = sc.nextInt();
		System.out.println("You have entered the student age as : "+age);
		
		System.out.println("Enter Student Id...");
		String studentId = sc.next();
		System.out.println("You have entered the student id as : "+studentId);
	}

}
