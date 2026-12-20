# Student Records

A modular JavaFX application for a student table. This snapshot introduces an `ObservableList`, table columns, and selection-based deletion. The Status column is an exercise starter.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in, `UserSession`, and sign out. |
| `step-2` | Exercise starter: calculate the derived status in `Student.status()`. |
| `step-3` | Prepared solution to the status exercise. |

See [TASKS.md](TASKS.md) before viewing `step-3`.

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**. The project uses a named Java module and in-memory sample data; no database is needed.

## How this snapshot works

`StudentData.sampleStudents()` returns `ObservableList<Student>`. `MainController` connects record fields to table columns, reads the selected row through `getSelectionModel().getSelectedItem()`, and removes it from the source list. The Status column calls `Student.status()`, which currently returns a placeholder until students complete the task.
