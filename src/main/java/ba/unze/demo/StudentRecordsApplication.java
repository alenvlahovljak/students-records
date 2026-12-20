package ba.unze.demo;

import ba.unze.demo.controllers.LoginController;
import ba.unze.demo.controllers.MainController;
import ba.unze.demo.model.UserSession;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentRecordsApplication extends Application {
    private Stage stage;
    private final UserSession session = new UserSession();

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        stage.setMinWidth(880);
        stage.setMinHeight(620);
        showLogin();
        stage.show();
    }

    public void showLogin() throws IOException {
        session.clear();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ba/unze/demo/views/login.fxml"));
        Parent root = loader.load();
        LoginController controller = loader.getController();
        controller.setApplication(this);
        setScene(root, "Sign in — Student Records");
    }

    public void showMain() throws IOException {
        if (session.currentUser().isEmpty()) {
            throw new IllegalStateException("No user is signed in.");
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ba/unze/demo/views/main.fxml"));
        Parent root = loader.load();
        MainController controller = loader.getController();
        controller.setApplication(this, session);
        setScene(root, "Student Records");
    }

    public UserSession session() {
        return session;
    }

    private void setScene(Parent root, String title) {
        Scene scene = new Scene(root, 1050, 700);
        scene.getStylesheets().add(getClass().getResource("/ba/unze/demo/css/global.css").toExternalForm());
        stage.setTitle(title);
        stage.setScene(scene);
    }
}
