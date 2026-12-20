# Exercise 2: combine two filters

Start from `step-4`. The search field and major box are visible, and `FilteredList`/`SortedList` are connected, but `updateFilter()` currently accepts every student.

Implement `updateFilter()` so a student remains visible only when **both** conditions hold:

1. The selected major is `All`, or it equals the student's major.
2. The trimmed search text is empty, or it appears in the student's first name, last name, or index number. Ignore case.

Keep the result in `filtered.setPredicate(...)`. Do not remove the `SortedList` binding. Try a major selection alone, a search alone, and both together. Before opening the `step-5` solution, explain why the final expression uses `&&` between the two conditions and `||` inside the name/index condition.
