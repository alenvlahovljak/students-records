package ba.unze.demo.service;

import ba.unze.demo.model.Student;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public final class PdfService {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy.");

    public void exportConfirmation(Student student, Path destination) throws IOException {
        String html = loadTemplate("confirmation.html")
                .replace("{{firstName}}", escape(student.firstName()))
                .replace("{{lastName}}", escape(student.lastName()))
                .replace("{{indexNumber}}", escape(student.indexNumber()))
                .replace("{{major}}", escape(student.major()))
                .replace("{{average}}", escape(average(student)))
                .replace("{{status}}", escape(student.status()))
                .replace("{{date}}", escape(today()));
        render(html, destination);
    }

    /** Receives the whole SortedList, not just the five rows visible on one page. */
    public void exportList(List<Student> students, Path destination) throws IOException {
        StringBuilder rows = new StringBuilder();
        for (Student student : students) {
            rows.append("<tr>")
                    .append(cell(student.firstName()))
                    .append(cell(student.lastName()))
                    .append(cell(student.indexNumber()))
                    .append(cell(student.major()))
                    .append(cell(average(student)))
                    .append(cell(student.status()))
                    .append("</tr>");
        }
        String html = loadTemplate("student-list.html")
                .replace("{{date}}", escape(today()))
                .replace("{{count}}", Integer.toString(students.size()))
                .replace("{{rows}}", rows.toString());
        render(html, destination);
    }

    private static String cell(String value) {
        return "<td>" + escape(value) + "</td>";
    }

    private static String average(Student student) {
        return String.format(Locale.US, "%.2f", student.average());
    }

    private static String today() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    /** Escape every value before inserting it into XHTML. */
    static String escape(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private static String loadTemplate(String name) throws IOException {
        try (InputStream input = PdfService.class.getResourceAsStream("/templates/" + name)) {
            if (input == null) throw new IOException("Missing PDF template: " + name);
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static void render(String html, Path destination) throws IOException {
        Path font = findFont();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.useFont(font.toFile(), "UnicodeFont");
        builder.withHtmlContent(html, null);
        builder.toStream(output);
        builder.run();
        Files.write(destination, output.toByteArray());
    }

    private static Path findFont() throws IOException {
        String configured = System.getenv("PDF_FONT_PATH");
        if (configured != null && !configured.isBlank()) {
            Path font = Path.of(configured);
            if (Files.isRegularFile(font) && Files.isReadable(font)) return font;
            throw new IOException("PDF_FONT_PATH does not point to a readable TrueType (.ttf) font: " + font);
        }
        String windows = System.getenv("SystemRoot");
        Path[] candidates = {
                Path.of("/System/Library/Fonts/Supplemental/Arial.ttf"),
                windows == null ? Path.of("C:/Windows/Fonts/arial.ttf") : Path.of(windows, "Fonts", "arial.ttf"),
                Path.of("/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"),
                Path.of("/usr/share/fonts/truetype/liberation2/LiberationSans-Regular.ttf")
        };
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate) && Files.isReadable(candidate)) return candidate;
        }
        throw new IOException("No TrueType font found. Set PDF_FONT_PATH to a .ttf font containing the required characters.");
    }
}
