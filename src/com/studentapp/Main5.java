package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main5 {
	
	private static List<Student> studentList;
	
	// Final Main class which is taking input from console

	public static void main(String[] args) {
		
		System.out.println("*************** Student Management System ***********");
		System.out.println("*************** Welcome ************");
		
		studentList = new ArrayList<>();
		
	
		Student std1 = new Student("Ashish Sahu",30,"S-11");
		
		std1.enrollCourse("Java");
		//std1.enrollCourse("Java");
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
		
		Student std4 = new Student("Bhupendra",28,"S-14");
		std4.enrollCourse("Java");
		std4.printStudentInfo();
		
		// adding student object into Student list
		studentList.add(std1);
		studentList.add(std2);
		studentList.add(std3);
		studentList.add(std4);
		
		
		Student studentresult = findStudentById("S-11");
		System.out.println("Result is :"+studentresult);
		
		sortByName();

	}
	
	// sorting the student list by name
	public static void sortByName() {
		
		Comparator<Student> studentNameComparator = new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
		};
		Collections.sort(studentList,studentNameComparator);
		System.out.println("Sorted Student List is :"+studentList);
		
	}
	
	// Searching for the student id from student list - using for stream and exception handling
	public static Student findStudentById(String studentId) {
		Student foundStudent = null;
		try {
		foundStudent = studentList.stream().filter(x ->x.getStudentId().equalsIgnoreCase(studentId))
				.findFirst()
				.orElseThrow(()-> new RuntimeException("No Data found!!"));
		}
		catch (Exception e) {
			System.err.println("Student with ID :"+studentId+ " not found!!");
		}
		return foundStudent;
	}

}
