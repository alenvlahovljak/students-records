package ba.unze.demo.controllers;

import ba.unze.demo.StudentRecordsApplication;
import ba.unze.demo.model.Student;
import ba.unze.demo.model.UserSession;
import ba.unze.demo.service.StudentData;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.Locale;

public class MainController {
    @FXML private Label userLabel;
    @FXML private TableView<Student> tableView;
    @FXML private TableColumn<Student, String> firstNameColumn;
    @FXML private TableColumn<Student, String> lastNameColumn;
    @FXML private TableColumn<Student, String> indexColumn;
    @FXML private TableColumn<Student, String> majorColumn;
    @FXML private TableColumn<Student, Double> averageColumn;
    @FXML private TableColumn<Student, String> statusColumn;
    @FXML private TextField searchField;
    @FXML private ComboBox<String> majorComboBox;
    private final ObservableList<Student> students = StudentData.sampleStudents();
    private FilteredList<Student> filtered;
    private SortedList<Student> sorted;
    private StudentRecordsApplication application;

    @FXML
    private void initialize() {
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        firstNameColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().firstName()));
        lastNameColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().lastName()));
        indexColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().indexNumber()));
        majorColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().major()));
        averageColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().average()));
        statusColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().status()));
        majorComboBox.getItems().add("All");
        students.stream().map(Student::major).distinct().sorted().forEach(majorComboBox.getItems()::add);
        majorComboBox.setValue("All");

        filtered = new FilteredList<>(students, student -> true);
        sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tableView.comparatorProperty());
        tableView.setItems(sorted);

        searchField.textProperty().addListener((obs, oldValue, newValue) -> updateFilter());
        majorComboBox.valueProperty().addListener((obs, oldValue, newValue) -> updateFilter());
    }

    private void updateFilter() {
        String query = searchField.getText().trim().toLowerCase(Locale.ROOT);
        String chosenMajor = majorComboBox.getValue();
        filtered.setPredicate(student -> {
            boolean matchesMajor = chosenMajor == null || "All".equals(chosenMajor)
                    || chosenMajor.equals(student.major());
            boolean matchesText = query.isEmpty()
                    || student.firstName().toLowerCase(Locale.ROOT).contains(query)
                    || student.lastName().toLowerCase(Locale.ROOT).contains(query)
                    || student.indexNumber().toLowerCase(Locale.ROOT).contains(query);
            return matchesMajor && matchesText;
        });
    }

    public void setApplication(StudentRecordsApplication application, UserSession session) {
        this.application = application;
        userLabel.setText("Signed in: " + session.currentUser().orElseThrow().fullName());
    }

    @FXML
    private void handleDelete() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Select a student in the table first.").showAndWait();
            return;
        }
        students.remove(selected);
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
