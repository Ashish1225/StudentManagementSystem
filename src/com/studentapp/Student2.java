package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student2 {
	
	// instance variables
	
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	// constructor
	public Student2(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)){
			this.name = name;
			this.age = age;
			this.studentId = studentId;	
			courses = new ArrayList<String>(); // initialization of courses
		}		
	}

	
	public void enrollCourse(String course) {
		if(validateCourseName(course)) {
			if(!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to "+ course + " successfully !!");				
			}else {
				System.err.println("Student is already enrolled to this Course :->"+course);
			}	
		}
	
	}
	
	public void printStudentInfo() {
		System.out.println("=============== Student informations ================");
		System.out.println("Student Name is :"+name);
		System.out.println("Student id is :"+studentId);
		System.out.println("Student age is :"+age);
		System.out.println("Enrolled for :"+courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}
	
	// validation instance variables methods
	
	public boolean validateAge(int age) {
		if (age >= 19 && age <=35) {
			return true;
		}
		else {
			System.err.println("Invalid Age!! Student age needs to be between 19 and 35.");
			return false;
		}
	}
	
	// validate Name is correct format
	public boolean validateName(String name) {
		
		String nameRegex = "^[A-Za-z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		
		if(nameMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid Name!! Please enter alphabets only");
			return false;
		}
	}
	
	// validate studentId
	
	public static boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-[0-9]+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid StudentID !! it should be S-123 format");
			return false;
		}		
	}
	
	public boolean validateCourseName(String course) {
		if(course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Python")) {
			return true;
		}else {
			System.err.println("invalid course Name!! please select courses from the list [java, DSA, python]");
			return false;
		}
	}

	// getter
	public String getStudentId() {
		return studentId;
	}


	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public List<String> getCourses() {
		return courses;
	}	
	
}
