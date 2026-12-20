package ba.unze.demo.controllers;

import ba.unze.demo.StudentRecordsApplication;
import ba.unze.demo.model.Student;
import ba.unze.demo.model.UserSession;
import ba.unze.demo.service.StudentData;
import ba.unze.demo.service.PdfService;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.IOException;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class MainController {
    private static final int PAGE_SIZE = 5;
    @FXML private Label userLabel;
    @FXML private Label pageLabel;
    @FXML private Pagination pagination;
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
    private final PdfService pdfService = new PdfService();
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
        sorted.addListener((ListChangeListener<Student>) change -> updatePages());
        pagination.setPageFactory(index -> {
            showPage(index);
            return tableView;
        });
        updatePages();

        searchField.textProperty().addListener((obs, oldValue, newValue) -> updateFilter());
        majorComboBox.valueProperty().addListener((obs, oldValue, newValue) -> updateFilter());
    }

    private void updatePages() {
        int count = Math.max(1, (sorted.size() + PAGE_SIZE - 1) / PAGE_SIZE);
        pagination.setPageCount(count);
        if (pagination.getCurrentPageIndex() >= count) {
            pagination.setCurrentPageIndex(count - 1);
        }
        showPage(pagination.getCurrentPageIndex());
    }

    private void showPage(int index) {
        int from = Math.min(index * PAGE_SIZE, sorted.size());
        int to = Math.min(from + PAGE_SIZE, sorted.size());
        tableView.getSelectionModel().clearSelection();
        tableView.setItems(FXCollections.observableArrayList(sorted.subList(from, to)));
        pageLabel.setText(sorted.isEmpty() ? "No results" :
                "Showing " + (from + 1) + "–" + to + " of " + sorted.size());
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
    private void handleExportSelected() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Select a student in the table first.").showAndWait();
            return;
        }
        Path destination = choosePdf("confirmation-" + selected.indexNumber() + ".pdf");
        if (destination == null) return;
        try {
            pdfService.exportConfirmation(selected, destination);
            showSuccess(destination);
        } catch (IOException | RuntimeException exception) {
            showError(exception);
        }
    }

    @FXML
    private void handleExportList() {
        if (sorted.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "There are no rows to export.").showAndWait();
            return;
        }
        Path destination = choosePdf("student-list.pdf");
        if (destination == null) return;
        try {
            // TODO: export all matching rows, not only the current page.
            pdfService.exportList(List.copyOf(tableView.getItems()), destination);
            showSuccess(destination);
        } catch (IOException | RuntimeException exception) {
            showError(exception);
        }
    }

    private Path choosePdf(String suggestedName) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save PDF");
        chooser.setInitialFileName(suggestedName);
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF document", "*.pdf"));
        File file = chooser.showSaveDialog(tableView.getScene().getWindow());
        return file == null ? null : file.toPath();
    }

    private void showSuccess(Path destination) {
        new Alert(Alert.AlertType.INFORMATION, "PDF saved: " + destination).showAndWait();
    }

    private void showError(Exception exception) {
        new Alert(Alert.AlertType.ERROR, "Export failed: " + exception.getMessage()).showAndWait();
        exception.printStackTrace();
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
