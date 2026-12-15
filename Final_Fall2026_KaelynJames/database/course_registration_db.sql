-- This holds the database for the course registration system

-- Create the database (DROP first so this script can be run again and reset everything)
DROP DATABASE IF EXISTS course_registration_db;
CREATE DATABASE IF NOT EXISTS course_registration_db;
USE course_registration_db;

-- Create table to store student course registration records
CREATE TABLE IF NOT EXISTS course_registrations (
	registration_id INT AUTO_INCREMENT PRIMARY KEY,
	student_id VARCHAR(20) NOT NULL,
	student_name VARCHAR(100) NOT NULL,
	course_code VARCHAR(20) NOT NULL,
	course_name VARCHAR(100) NOT NULL,
	semester VARCHAR(20) NOT NULL,
	registration_date DATE NOT NULL
);

-- Check saved results (newest first)
SELECT * FROM course_registrations ORDER BY registration_id DESC;