// This class represents a student in the registration system
package com.kj.wk14.exam;

//Create Student class
public class Student {

	// Create fields
	private String studentId;
	private String studentName;

	// Constructor to create a Student object
	public Student(String studentId, String studentName) {
		this.studentId = studentId;
		this.studentName = studentName;
	}

	// Returns student ID
	public String getStudentId() {
		return studentId;
	}

	// Returns student full name
	public String getStudentName() {
		return studentName;
	}
}