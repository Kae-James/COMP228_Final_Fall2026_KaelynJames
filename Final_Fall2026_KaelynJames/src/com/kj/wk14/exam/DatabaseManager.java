// This class handles MySQL JDBC connection, INSERT, and SELECT operations
package com.kj.wk14.exam;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Create DatabaseManager class
public class DatabaseManager {

	// Host, port, databse name, credentials
	private static final String URL = "jdbc:mysql://localhost:3306/course_registration_db";
	private static final String USER = "root";
	private static final String PASSWORD = "";

	// Opens new MySQL connection using JDBC DriverManager
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	// Inserts registration row with parameterized PreparedStatement
	public static void insertRegistration(Registration reg) throws SQLException {
		String sql = "INSERT INTO course_registrations "
				+ "(student_id, student_name, course_code, course_name, semester, registration_date) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		// Try-with-resources automatically closes Connection and PreparedStatement
		try (Connection conn = getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			// Bind user values to placeholders instead of string concatenation
			stmt.setString(1, reg.getStudentId());
			stmt.setString(2, reg.getStudentName());
			stmt.setString(3, reg.getCourseCode());
			stmt.setString(4, reg.getCourseName());
			stmt.setString(5, reg.getSemester());
			stmt.setDate(6, Date.valueOf(reg.getRegistrationDate()));

			// Execute INSERT statement
			stmt.executeUpdate();
		}
	}

	// Retrieves all registration records from the database using SELECT
	public static List<Registration> fetchRegistrations() throws SQLException {
		String sql = "SELECT registration_id, student_id, student_name, course_code, course_name, semester, registration_date "
				+ "FROM course_registrations ORDER BY registration_id DESC";
		List<Registration> records = new ArrayList<>();

		// Try-with-resources automatically closes Connection, PreparedStatement, and ResultSet
		try (Connection conn = getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			// Read each row and build Student, Course, and Registration objects
			while (rs.next()) {
				int id = rs.getInt("registration_id");
				Student student = new Student(
						rs.getString("student_id"),
						rs.getString("student_name")
				);
				Course course = new Course(
						rs.getString("course_code"),
						rs.getString("course_name")
				);
				String semester = rs.getString("semester");
				Date sqlDate = rs.getDate("registration_date");
				records.add(new Registration(id, student, course, semester, sqlDate.toLocalDate()));
			}
		}

		return records;
	}
}