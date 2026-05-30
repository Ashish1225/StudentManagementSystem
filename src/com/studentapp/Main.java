package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("*********** Welcome ************");
		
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


	}

}
