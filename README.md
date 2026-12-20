# Student Records

A modular JavaFX application with a paged student table and two PDF exports. This snapshot is the final small exercise starter: the list export currently contains only the visible page.

## Teaching steps

| Branch | What changes |
| --- | --- |
| `step-1` | Sign in and `UserSession`. |
| `step-2` | Derived-status exercise starter. |
| `step-3` | Derived-status solution. |
| `step-4` | Combined-filter exercise starter. |
| `step-5` | Combined-filter solution. |
| `step-6` | Pagination. |
| `step-7` | Exercise starter: export every matching row across pages. |
| `step-8` | Prepared PDF-list solution. |

Read [TASKS.md](TASKS.md) before looking at `step-8`.

## Run

Open this folder as a Maven project with **JDK 25**. Select the shared IntelliJ **Launcher** configuration, or run `./mvnw javafx:run` (`mvnw.cmd javafx:run` on Windows). Sign in with **instructor / demo123**. Run `./mvnw test` to check the PDF service.

## How this snapshot works

The PDF service loads XHTML templates, escapes student values, registers a TrueType font, and writes a PDF to the location chosen with `FileChooser`. Confirmation export uses the selected row. List export should use the complete `SortedList`, but the starter deliberately passes the table's current page so students can trace the data flow and correct it.
