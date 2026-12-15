// This class represents a course in the registration system
package com.kj.wk14.exam;

// Create Course class
public class Course {

	// Course fields
	private String courseCode;
	private String courseName;

	// Constructor to create a Course object
	public Course(String courseCode, String courseName) {
		this.courseCode = courseCode;
		this.courseName = courseName;
	}

	// Returns course code
	public String getCourseCode() {
		return courseCode;
	}

	// Returns course name
	public String getCourseName() {
		return courseName;
	}
}