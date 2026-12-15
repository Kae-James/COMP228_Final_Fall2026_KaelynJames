// This class implements Runnable to query registration records off the JavaFX UI thread
package com.kj.wk14.exam;

import java.util.List;
import java.util.function.Consumer;
import javafx.application.Platform;

// Create LoadRegistrationTask class
public class LoadRegistrationTask implements Runnable {

	// Callbacks passed from Main so UI updates stay on JavaFX Application Thread
	private final Consumer<List<Registration>> onSuccess;
	private final Consumer<Exception> onError;

	// Constructor accepting success and error callbacks
	public LoadRegistrationTask(Consumer<List<Registration>> onSuccess, Consumer<Exception> onError) {
		this.onSuccess = onSuccess;
		this.onError = onError;
	}

	// Executes database SELECT in background thread and posts result with Platform.runLater()
	@Override
	public void run() {
		try {
			List<Registration> registrations = DatabaseManager.fetchRegistrations();
			Platform.runLater(() -> onSuccess.accept(registrations));
		} catch (Exception ex) {
			Platform.runLater(() -> onError.accept(ex));
		}
	}
}
