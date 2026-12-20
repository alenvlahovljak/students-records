package ba.unze.demo.controllers;

import ba.unze.demo.StudentRecordsApplication;
import ba.unze.demo.model.UserSession;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

public class MainController {
    @FXML private Label userLabel;
    private StudentRecordsApplication application;

    public void setApplication(StudentRecordsApplication application, UserSession session) {
        this.application = application;
        userLabel.setText("Signed in: " + session.currentUser().orElseThrow().fullName());
    }

    @FXML
    private void handleLogout() {
        try {
            application.showLogin();
        } catch (IOException exception) {
            userLabel.setText("Sign-out failed.");
            exception.printStackTrace();
        }
    }
}
