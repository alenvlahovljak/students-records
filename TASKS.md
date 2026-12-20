# Exercise 3: export all matching rows

Start from `step-7`. Both PDF buttons work, but **Export list (PDF)** currently exports only the five rows visible on the active page.

In `MainController.handleExportList()`, change the list passed to `pdfService.exportList(...)` so it includes **all** students that match the current search and major filter, in the table's sorted order. Do not change `PdfService`, the page size, or the selected-student export.

To check your result:

1. Clear the filters so there are three pages.
2. Sort by Average and move to page 2.
3. Export the list and verify that all 15 students appear, in the sorted order.
4. Apply a major filter and export again. Only matching students should appear, across every page.

Explain why `tableView.getItems()` is not the right source for this report. Compare your one-line change with the `step-8` solution after trying it.
