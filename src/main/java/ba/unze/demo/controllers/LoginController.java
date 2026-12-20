package ba.unze.demo.controllers;

import ba.unze.demo.StudentRecordsApplication;
import ba.unze.demo.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;
    private StudentRecordsApplication application;

    public void setApplication(StudentRecordsApplication application) {
        this.application = application;
    }

    @FXML
    private void handleLogin() {
        // Classroom credentials. The authentication project shows database-backed sign-in.
        if (!"instructor".equals(usernameField.getText().trim())
                || !"demo123".equals(passwordField.getText())) {
            messageLabel.setText("Incorrect username or password.");
            return;
        }
        application.session().signIn(new User("instructor", "Course Instructor", "INSTRUCTOR"));
        try {
            application.showMain();
        } catch (IOException exception) {
            application.session().clear();
            messageLabel.setText("The main window could not be opened.");
            exception.printStackTrace();
        }
    }
}
