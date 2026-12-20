# Student Records

A JavaFX application for signing in, browsing student records, filtering and sorting a table, moving between pages, and exporting PDF documents. It uses JDK 25, Maven, FXML, CSS, Java modules, and OpenHTMLtoPDF. The `main` branch contains the completed application.

## Teaching steps

Each `step-N` branch is a cumulative snapshot. Each step has its own commit; `main` points to the completed Step 9 application. Exercise starters compile and include `TASKS.md`; try them before opening the following solution branch.

| Branch | What changes |
| --- | --- |
| `step-1` | Start the modular JavaFX project, sign in, store a `UserSession`, and sign out. |
| `step-2` | Exercise starter: calculate status from the average. |
| `step-3` | Solution to the derived-status exercise. |
| `step-4` | Exercise starter: combine text search with the major filter. |
| `step-5` | Solution to the combined-filter exercise; sorting follows table headers. |
| `step-6` | Add `Pagination` with five rows per page. |
| `step-7` | Exercise starter: make list export include all filtered and sorted pages. |
| `step-8` | Solution to the complete PDF-list exercise. |
| `step-9` | Add new students dynamically to the source `ObservableList`. |

To inspect a snapshot, run `git switch step-4` and read `TASKS.md`. Return to the completed application with `git switch main`.

## Run

1. Open `student-records` as a Maven project in IntelliJ IDEA and select **JDK 25**. Reload Maven after switching teaching branches.
2. Select the shared **Launcher** configuration from `.run/Launcher.run.xml`. It includes `--enable-native-access=javafx.graphics`. IntelliJ should launch the named module with `-m ba.unze.demo/ba.unze.demo.Launcher`. If an older local Launcher configuration still launches everything with `-classpath`, choose the shared configuration instead.
3. Alternatively, run `./mvnw javafx:run` on macOS/Linux or `mvnw.cmd javafx:run` on Windows.
4. Sign in with **instructor / demo123**.

These are local classroom credentials. `UserSession` stores a password-free `User` until sign-out. The student records are in memory, so no database setup is required and reopening the main screen restores the sample data.

## How the completed app works

### Session and student table

`StudentRecordsApplication` owns one `UserSession`, loads `login.fxml` and `main.fxml`, and passes itself to their controllers. Sign-in sets the current user; sign-out clears it. `showMain()` refuses to open when nobody is signed in.

`StudentData.sampleStudents()` creates the source `ObservableList<Student>`. Table columns show first name, last name, index number, major, and average. The **Status** column calls `Student.status()`: Excellent for 9.00 or above, Very good for 8.00 or above, Good for 7.00 or above, and Satisfactory otherwise. Status is derived rather than stored in the record.

### Search, sort, selection, and pages

`FilteredList` combines the text in the search field with the major selected in the `ComboBox`. **All** disables the major filter. `SortedList` wraps the filtered list and binds its comparator to `tableView.comparatorProperty()`, so clicking a column header sorts the complete result. `Pagination` displays five rows from that result on each page and updates when the result changes.

**Delete selected** reads `tableView.getSelectionModel().getSelectedItem()`. It warns when no row is selected and otherwise removes that student from the source `ObservableList`. The displayed rows and page count then update.

**Add student** validates the five form values, rejects duplicate index numbers, and adds a new `Student` to the same source list. The controller clears active filters, moves to the new student's page, and selects the row. Sorting, pagination, the derived status, and PDF list export all use the updated data. The change lasts until the main screen is reopened because this project stores records only in memory.

### PDF export

**Export confirmation (PDF)** uses the selected student. **Export list (PDF)** uses every currently filtered and sorted student, including rows on other pages. A JavaFX `FileChooser` lets the user choose the destination. After an export attempt, an `Alert` reports success or an error. Cancelling the chooser leaves the files unchanged.

`PdfService` loads the XHTML templates in `src/main/resources/templates`, replaces placeholders, escapes HTML-sensitive characters in student data, and renders with OpenHTMLtoPDF. The confirmation template uses `{{firstName}}`, `{{lastName}}`, `{{indexNumber}}`, `{{major}}`, `{{average}}`, `{{status}}`, and `{{date}}`. The list template inserts escaped table cells into `{{rows}}`.

The service registers a TrueType font with `PdfRendererBuilder.useFont(...)`. It checks macOS Arial, Windows Arial, Linux DejaVu Sans, and Linux Liberation Sans. If none is available, set `PDF_FONT_PATH` to a readable `.ttf` file that contains `č, ć, ž, š, đ`:

```sh
PDF_FONT_PATH=/path/to/DejaVuSans.ttf ./mvnw javafx:run
```

In IntelliJ, add `PDF_FONT_PATH` under **Run → Edit Configurations → Launcher → Environment variables**. An invalid path produces an error message instead of a PDF with missing glyphs.

## Where to look in the code

| File | Responsibility |
| --- | --- |
| `src/main/java/module-info.java` | Named module and FXML access. |
| `.run/Launcher.run.xml` | Shared IntelliJ launch settings. |
| `src/main/java/ba/unze/demo/model/UserSession.java` | The signed-in user. |
| `src/main/java/ba/unze/demo/model/Student.java` | Student fields and derived status. |
| `src/main/java/ba/unze/demo/controllers/MainController.java` | Table, filters, sorting, pages, selection, and export actions. |
| `src/main/java/ba/unze/demo/service/PdfService.java` | XHTML substitution, escaping, font selection, and PDF rendering. |
| `src/main/resources/ba/unze/demo/views/main.fxml` | Main window and `TableView`. |
| `src/main/resources/ba/unze/demo/css/global.css` | Window styles. |

## Check the result

Run `./mvnw test` (`mvnw.cmd test` on Windows). The tests generate both PDFs and extract their text to check accented characters, escaped markup, and list order. For the UI, try an empty selection, combine a search with a major filter, sort by average, change pages, delete a row, add a student, and export the updated result.
