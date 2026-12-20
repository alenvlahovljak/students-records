# Exercise 1: calculate student status

Start from the `step-2` branch. The table already displays a Status column, but `Student.status()` still returns a placeholder.

Change only `Student.status()` so it returns:

| Average | Status |
| --- | --- |
| 9.00 or higher | `Excellent` |
| 8.00 to below 9.00 | `Very good` |
| 7.00 to below 8.00 | `Good` |
| Below 7.00 | `Satisfactory` |

Use `if` checks from the highest boundary down. Do not add a `status` field to the record: it must remain a calculated value. Before checking the `step-3` solution, predict the labels for 9.00, 8.00, 7.00, and 6.99. Then run the table and compare your predictions with the sample students.
