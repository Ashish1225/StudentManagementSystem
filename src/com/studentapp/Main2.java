package com.studentapp;

import java.util.ArrayList;
import java.util.List;

public class Main2 {
	
	
	private static List<Student> studentList;

	public static void main(String[] args) {
		
		System.out.println("*********** Student Management System ***********");
		System.out.println("*********** Welcome ************");
		
		studentList = new ArrayList<>();
		
	
		Student std1 = new Student("Ashish Sahu",30,"S-11");
		
		std1.enrollCourse("Java");
		std1.enrollCourse("Java");
		//std1.enrollCourse("Playwright with JavaScript");
		//std1.enrollCourse("Playwright with JavaScript");
		System.out.println(std1);
		std1.printStudentInfo();
		
		
		Student std2 = new Student("Mangal",30,"S-12");
		std2.enrollCourse("Python");
		std2.printStudentInfo();
		
		
		Student std3 = new Student("Vineet",27,"S-13");
		std3.enrollCourse("DSA");
		std3.printStudentInfo();
		
		// adding student object into Student list
		studentList.add(std1);
		studentList.add(std2);
		studentList.add(std3);
		
		
		findStudentById("S-11");

	}
	
	// using for loop
	public static void findStudentById(String studentId) {
		boolean found = false;
		
		for(Student student :studentList) {
			if(student.getStudentId().equals(studentId)) {
				System.out.println("****************Student Found:**************");
	            student.printStudentInfo();
				found = true;
				break;
			}			
		}
		 if (!found) {
		        System.out.println("Error: Student ID not found -> " + studentId);
		    }
	}

}
