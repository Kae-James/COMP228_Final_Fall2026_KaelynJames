// This class runs Student Course Registration System
package com.kj.wk14.exam;

import java.time.LocalDate;
import java.util.List;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Create Main class that extends Application
public class Main extends Application {

	// Input fields for student, course, semester and date
	private final TextField studentIdField = new TextField();
	private final TextField studentNameField = new TextField();
	private final TextField courseCodeField = new TextField();
	private final TextField courseNameField = new TextField();
	private final ComboBox<String> semesterBox = new ComboBox<>();
	private final DatePicker registrationDatePicker = new DatePicker(LocalDate.now());

	// Buttons for side menu and form
	private final Button navRegisterButton = new Button("Registration Form");
	private final Button navViewButton = new Button("View Registrations");
	private final Button registerButton = new Button("Register Student");
	private final Button viewButton = new Button("View Registrations");
	private final Button clearButton = new Button("Clear");

	// Status label and TableView for saved registrations
	private final Label statusLabel = new Label("Ready.");
	private final TableView<Registration> registrationTable = new TableView<>();
	private final ObservableList<Registration> registrationData = FXCollections.observableArrayList();

	// Holds success message until table finishes loading
	private String successMessage = null;

	// Builds layout and connects button actions
	@Override
	public void start(Stage stage) {
		semesterBox.getItems().addAll("Fall", "Winter", "Summer");
		semesterBox.setPromptText("Select Semester");
		setupTableColumns();
		registrationTable.setItems(registrationData);

		// BorderPane is main layout container
		BorderPane root = new BorderPane();
		root.setTop(createHeader());
		root.setLeft(createSideMenu());
		root.setCenter(createCenterContent());
		root.setBottom(createStatusBar());

		// Button event handlers with setOnAction()
		registerButton.setOnAction(event -> handleRegisterStudent());
		viewButton.setOnAction(event -> startLoadRegistrationsThread());
		navRegisterButton.setOnAction(event -> studentIdField.requestFocus());
		navViewButton.setOnAction(event -> startLoadRegistrationsThread());
		clearButton.setOnAction(event -> {
			clearFormFields();
			statusLabel.setText("Form cleared.");
		});

		// Light colours for form buttons
		registerButton.setStyle("-fx-background-color: #D8B4F8; -fx-font-weight: bold;");
		viewButton.setStyle("-fx-background-color: #BAE6FD; -fx-font-weight: bold;");
		clearButton.setStyle("-fx-background-color: #FBCFE8; -fx-font-weight: bold;");

		stage.setTitle("Student Course Registration System");
		stage.setScene(new Scene(root, 900, 620));
		stage.show();
	}

	// Creates top header with logo, title and subtitle
	private HBox createHeader() {
		HBox header = new HBox(12);
		header.setPadding(new Insets(12));
		header.setStyle("-fx-background-color: #B880C0;");

		// Adds logo only if logo.png is found
		var logoStream = getClass().getResourceAsStream("/logo.png");
		if (logoStream != null) {
			ImageView logoView = new ImageView(new Image(logoStream));
			logoView.setFitWidth(40);
			logoView.setFitHeight(40);
			logoView.setPreserveRatio(true);
			header.getChildren().add(logoView);
		} else {
			statusLabel.setText("Note: Logo image not found.");
		}

		Label titleLabel = new Label("Student Course Registration System");
		titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
		Label subtitleLabel = new Label("Register students for courses and view existing registrations here!");
		subtitleLabel.setStyle("-fx-font-size: 13px;");

		// VBox stacks title and subtitle
		header.getChildren().add(new VBox(2, titleLabel, subtitleLabel));
		return header;
	}

	// Creates VBox on left with two side buttons
	private VBox createSideMenu() {
		navRegisterButton.setMaxWidth(Double.MAX_VALUE);
		navViewButton.setMaxWidth(Double.MAX_VALUE);
		VBox sideMenu = new VBox(10, navRegisterButton, navViewButton);
		sideMenu.setPadding(new Insets(15));
		sideMenu.setStyle("-fx-background-color: #ECF0F1;");
		return sideMenu;
	}

	// Creates center VBox with GridPane form, HBox buttons and TableView
	private VBox createCenterContent() {
		studentIdField.setPromptText("S1001");
		studentNameField.setPromptText("Alex Janes");
		courseCodeField.setPromptText("COMP228");
		courseNameField.setPromptText("Java Programming");

		// GridPane arranges labels and inputs in rows and columns
		GridPane formGrid = new GridPane();
		formGrid.setHgap(10);
		formGrid.setVgap(10);
		formGrid.setPadding(new Insets(15));
		formGrid.addRow(0, new Label("Student ID:"), studentIdField);
		formGrid.addRow(1, new Label("Student Name:"), studentNameField);
		formGrid.addRow(2, new Label("Course Code:"), courseCodeField);
		formGrid.addRow(3, new Label("Course Name:"), courseNameField);
		formGrid.addRow(4, new Label("Semester:"), semesterBox);
		formGrid.addRow(5, new Label("Registration Date:"), registrationDatePicker);

		// HBox holds three form buttons side by side
		HBox buttonBar = new HBox(12, registerButton, viewButton, clearButton);
		buttonBar.setPadding(new Insets(0, 15, 15, 15));

		VBox centerBox = new VBox(10, formGrid, buttonBar, registrationTable);
		centerBox.setPadding(new Insets(10));
		return centerBox;
	}

	// Creates bottom bar with status label
	private HBox createStatusBar() {
		HBox statusBar = new HBox(statusLabel);
		statusBar.setPadding(new Insets(10, 15, 10, 15));
		statusBar.setStyle("-fx-background-color: #F4F6F7;");
		return statusBar;
	}

	// Adds one TableView column linked to Registration getter
	private void addColumn(String title, String property) {
		TableColumn<Registration, Object> column = new TableColumn<>(title);
		column.setCellValueFactory(new PropertyValueFactory<>(property));
		registrationTable.getColumns().add(column);
	}

	// Sets up all seven TableView columns
	private void setupTableColumns() {
		addColumn("Reg ID", "registrationId");
		addColumn("Student ID", "studentId");
		addColumn("Student Name", "studentName");
		addColumn("Course Code", "courseCode");
		addColumn("Course Name", "courseName");
		addColumn("Semester", "semester");
		addColumn("Registration Date", "registrationDate");
	}

	// Validates inputs and inserts registration into MySQL
	private void handleRegisterStudent() {
		String studentId = studentIdField.getText().trim();
		String studentName = studentNameField.getText().trim();
		String courseCode = courseCodeField.getText().trim();
		String courseName = courseNameField.getText().trim();
		String semester = semesterBox.getValue();
		LocalDate regDate = registrationDatePicker.getValue();

		// Checks every required field before saving
		if (studentId.isEmpty() || studentName.isEmpty() || courseCode.isEmpty() || courseName.isEmpty()) {
			statusLabel.setText("Error: Student ID, Student Name, Course Code, and Course Name are required.");
			return;
		}
		if (semester == null) {
			statusLabel.setText("Error: Please select a semester.");
			return;
		}
		if (regDate == null) {
			statusLabel.setText("Error: Please select a valid registration date.");
			return;
		}

		try {
			Registration registration = new Registration(
					new Student(studentId, studentName), new Course(courseCode, courseName), semester, regDate);
			DatabaseManager.insertRegistration(registration);
			successMessage = "Success: Student " + studentId + " registered for " + courseCode + ".";
			clearFormFields();
			startLoadRegistrationsThread();
		} catch (Exception ex) {
			// Shows database or unexpected errors without crashing app
			statusLabel.setText("Database Error: Could not save registration (" + ex.getMessage() + ").");
		}
	}

	// Clears all form inputs and resets date to today
	private void clearFormFields() {
		studentIdField.clear();
		studentNameField.clear();
		courseCodeField.clear();
		courseNameField.clear();
		semesterBox.setValue(null);
		registrationDatePicker.setValue(LocalDate.now());
	}

	// Starts background Thread using LoadRegistrationTask (Runnable)
	private void startLoadRegistrationsThread() {
		viewButton.setDisable(true);
		statusLabel.setText("Loading registrations...");
		Thread workerThread = new Thread(new LoadRegistrationTask(this::showRegistrations, this::showLoadError), "LoadRegistrationsThread");
		workerThread.setDaemon(true);
		workerThread.start();
	}

	// Called by LoadRegistrationTask through Platform.runLater() to fill TableView
	void showRegistrations(List<Registration> records) {
		registrationData.setAll(records);
		viewButton.setDisable(false);

		// Shows success message after registering, otherwise shows record count
		if (successMessage != null) {
			statusLabel.setText(successMessage);
			successMessage = null;
		} else {
			statusLabel.setText("Loaded " + records.size() + " registration record(s).");
		}
	}

	// Called by LoadRegistrationTask through Platform.runLater() when loading fails
	void showLoadError(Exception ex) {
		successMessage = null;
		viewButton.setDisable(false);
		statusLabel.setText("Error loading registrations: " + ex.getMessage());
	}

	// Launches JavaFX application
	public static void main(String[] args) {
		launch(args);
	}
}