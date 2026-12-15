# COMP228 Final - Fall2026 - Course Registration System

Kaelyn James

Centennial College

Java Programming (COMP228)

Professor Vivek Ahuja

15 December 2026

This final exam is a JavaFX application that manages student course registrations. All records are saved to and loaded from a MySQL database using JDBC.

## Database Setup
1. Open MySQL Workbench and connect to your local MySQL server.
2. Open "database/course_registration_db.sql".
3. Run the whole script. It creates the "course_registration_db" database and the "course_registrations" table.

Running the script again deletes the database and all saved registrations, then creates it again.

## Database Configuration

1. Open "src/com/kj/wk14/exam/DatabaseManager.java"
2. Set the "PASSWORD" value to your own MySQL root password

- Connection address is jdbc:mysql://localhost:3306/course_registration_db
- Username is "root
- Password is "" (your password)

## Eclipse Setup

1. In Eclipse, choose "File", then "Import", then "Existing Projects into Workspace", and select this project folder
2. Right-click the project and choose "Properties", then "Java Build Path", then "Libraries"
3. Select "Modulepath", click "Add External JARs" and add every jar file from the "lib" folder of the JavaFX SDK
4. Select "Classpath", click "Add External JARs" and add the MySQL Connector/J jar file
5. Under "Java Compiler", make sure the compliance level is 25
6. Click "Apply and Close"

The jar locations saved in this project come from my computer. If Eclipse shows missing libraries, remove them from the build path and add them again from where they are on your computer

## How to Run

1. Make sure MySQL is running.
2. Right-click "Main.java" in the "com.kj.wk14.exam" package and choose "Run As", then "Java Application".
3. Fill in every field, choose a semester and click "Register Student".
4. Click "View Registrations" to load all saved records into the table.