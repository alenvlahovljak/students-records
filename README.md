# Student Records

A modular JavaFX application with a searchable student table. This snapshot provides the search and major controls as an exercise starter; students implement their combined predicate.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in, `UserSession`, and sign out. |
| `step-2` | Exercise starter: calculate status. |
| `step-3` | Status solution. |
| `step-4` | Exercise starter: combine text search and major filtering. |
| `step-5` | Prepared filter solution. |

Read [TASKS.md](TASKS.md) before looking at `step-5`.

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**.

## How this snapshot works

`FilteredList` wraps the source `ObservableList`. `SortedList` wraps the filtered list, and its comparator follows the table comparator. Text and major change listeners call `updateFilter()`. The TODO predicate currently accepts every student, giving students one focused method to complete.
