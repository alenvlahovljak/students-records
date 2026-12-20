# Student Records

A modular JavaFX application for a student table. This snapshot completes the derived-status exercise. The `main` branch contains the full application.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in, `UserSession`, and sign out. |
| `step-2` | Exercise starter: calculate the derived status. |
| `step-3` | Solution: return the correct label from `Student.status()`. |

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**. Student data is in memory.

## How this snapshot works

`StudentData.sampleStudents()` creates an `ObservableList<Student>` for the table. `Student.status()` checks the average from highest threshold to lowest and derives the label without storing a separate status field. `MainController` connects each column to a record value and removes a selected student from the source list. With no selection, deletion shows a warning.
