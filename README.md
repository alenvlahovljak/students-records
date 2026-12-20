# Student Records

A modular JavaFX application with a searchable and sortable student table. This snapshot completes the combined-filter exercise.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in, `UserSession`, and sign out. |
| `step-2` | Derived-status exercise starter. |
| `step-3` | Derived-status solution. |
| `step-4` | Combined-filter exercise starter. |
| `step-5` | Search, major filter, and sorting solution. |

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**.

## How this snapshot works

`updateFilter()` combines an optional text query with the selected major. `All` disables only the major condition. The text condition searches first name, last name, and index number without case sensitivity. The `FilteredList` remains connected to the source list, and `SortedList.comparatorProperty()` is bound to the table comparator so header clicks sort the current result.
