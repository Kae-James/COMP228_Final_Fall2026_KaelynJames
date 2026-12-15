// This class represents saved course registration record
package com.kj.wk14.exam;

import java.time.LocalDate;

// Create Registration class
public class Registration {

	// Registration fields
	private int registrationId;
	private Student student;
	private Course course;
	private String semester;
	private LocalDate registrationDate;

	// Constructor for new registration (database creates ID)
	public Registration(Student student, Course course, String semester, LocalDate registrationDate) {
		this(0, student, course, semester, registrationDate);
	}

	// Constructor for existing records loaded from database
	public Registration(int registrationId, Student student, Course course, String semester, LocalDate registrationDate) {
		this.registrationId = registrationId;
		this.student = student;
		this.course = course;
		this.semester = semester;
		this.registrationDate = registrationDate;
	}

	// Getters used by TableView columns and DatabaseManager
	public int getRegistrationId() { return registrationId; }
	public String getStudentId() { return student.getStudentId(); }
	public String getStudentName() { return student.getStudentName(); }
	public String getCourseCode() { return course.getCourseCode(); }
	public String getCourseName() { return course.getCourseName(); }
	public String getSemester() { return semester; }
	public LocalDate getRegistrationDate() { return registrationDate; }
}