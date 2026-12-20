# Student Records

A modular JavaFX application for searching, sorting, and paging through student records. This snapshot adds pagination after the two transformation lists.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in, `UserSession`, and sign out. |
| `step-2` | Derived-status exercise starter. |
| `step-3` | Derived-status solution. |
| `step-4` | Combined-filter exercise starter. |
| `step-5` | Combined-filter solution. |
| `step-6` | Add five-row pages after filtering and sorting. |

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**.

## How this snapshot works

`Pagination` displays five rows from the `SortedList` at a time. The list has already been filtered and sorted, so a page is only a view of the result. `updatePages()` recalculates the count after changes and clamps an invalid page index. `showPage()` copies the current range into the visible table. The source `ObservableList` remains the single source of truth.
