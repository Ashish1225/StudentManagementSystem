package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class Main6 {

	private static List<Student2> studentList;
	private static Scanner scanner;

	// Final Main class which is taking input from console

	public static void main(String[] args) {

		System.out.println("*************** Student Management System ***********");
		System.out.println("*************** Welcome ************");

		scanner = new Scanner(System.in);
		studentList = new ArrayList<>();
		while (true) {
			System.out.println("Select an option.....");
			System.out.println("1. Register a Student");
			System.out.println("2. Find student with studentId");
			System.out.println("3. List all Student information");
			System.out.println("4. Sort the Student list based on name");
			System.out.println("5. Exit");
			

			int option = scanner.nextInt();
			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid option selected ! enter between 1 to 5");

			}
		}

	}

	private static void exit() {
		System.exit(0);
	}

	private static void sortByName() {
		Comparator<Student2> studentNameComparator = new Comparator<Student2>() {

			@Override
			public int compare(Student2 o1, Student2 o2) {
				
				return o1.getName().compareTo(o2.getName());
			}
		};
		Collections.sort(studentList,studentNameComparator);
		System.out.println("Sorted Student List is :"+studentList);
	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
			System.out.println("---------------------- All Student Informaiton --------------------");
			for (Student2 student : studentList) {
				student.printStudentInfo();
			}
		}else {
			System.err.println("Student List is empty , no record found..");
		}	
	}

	private static void findStudentById(Scanner scanner) {
		String studentId = scanner.next();

	    Student2 foundStudent = studentList.stream()
	            .filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
	            .findFirst()
	            .orElse(null);

	    if (foundStudent == null) {
	        System.err.println("Student with ID: " + studentId + " not found!!");
	        return;
	    }

	    System.out.println("Student found: " + foundStudent);
		
	}

	private static void enrollStudent(Scanner scanner) {
		scanner.nextLine();
		System.out.println("Enter the Student Name");
		String studentName = scanner.nextLine();

		System.out.println("Enter the Student age");
		int studentAge = scanner.nextInt();
		
		String studentId;
		while(true) {
			System.out.println("Enter the Student id");
			studentId = scanner.next();
			
			if(!Student2.validateStudentId(studentId)) {
				continue;
			}
			boolean alreadyExist = false;
			for (Student2 student : studentList) {
			    if (student.getStudentId().equalsIgnoreCase(studentId)) {
			        alreadyExist = true;
			        break;
			    }
			}
			if(alreadyExist) {
				System.err.println("Student ID already exists. Please enter another Student ID.");
		        continue;
			}
			break;
		}
	
		Student2 newStudent = new Student2(studentName, studentAge, studentId);
		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter the course to be enrolled.... Type Done to exit");
			String courseName = scanner.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}
		newStudent.printStudentInfo();

	}

}
