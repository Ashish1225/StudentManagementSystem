package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class Main5 {

	private static List<Student> studentList;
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
		Comparator<Student> studentNameComparator = new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				
				return o1.getName().compareTo(o2.getName());
			}
		};
		Collections.sort(studentList,studentNameComparator);
		System.out.println("Sorted Student List is :"+studentList);
	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
			System.out.println("---------------------- All Student Informaiton --------------------");
			for (Student student : studentList) {
				student.printStudentInfo();
			}
		}else {
			System.err.println("Student List is empty , no record found..");
		}	
	}

	private static void findStudentById(Scanner scanner2) {
		String studentId = scanner2.next();
		Student foundStudent = null;
		try {
			foundStudent = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No Data found!!"));
		} catch (Exception e) {
			System.err.println("Student with ID :" + studentId + " not found!!");
		}
		foundStudent.printStudentInfo();
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter the Student Name");
		String studentName = scanner2.next();

		System.out.println("Enter the Student age");
		int studentAge = scanner2.nextInt();

		System.out.println("Enter the Student id");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter the course to be enrolled.... Type Done to exit");
			String courseName = scanner2.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}
		newStudent.printStudentInfo();

	}

}
