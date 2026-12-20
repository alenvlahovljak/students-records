package ba.unze.demo.service;

import ba.unze.demo.model.Student;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PdfServiceTest {
    @TempDir Path directory;

    @Test
    void confirmationEscapesMarkupAndKeepsUnicodeLetters() throws Exception {
        Student student = new Student("Alice & <Mia>", "O'Connor", "IB-čćžšđ", "Computer Science", 9.2);
        Path output = directory.resolve("confirmation.pdf");
        new PdfService().exportConfirmation(student, output);
        try (var pdf = Loader.loadPDF(output.toFile())) {
            String text = new PDFTextStripper().getText(pdf);
            assertTrue(text.contains("Alice & <Mia>"), text);
            assertTrue(text.contains("O'Connor"), text);
            assertTrue(text.contains("IB-čćžšđ"), text);
            assertTrue(text.contains("Excellent"), text);
        }
    }

    @Test
    void listContainsEveryStudentInProvidedOrder() throws Exception {
        Path output = directory.resolve("student-list.pdf");
        new PdfService().exportList(List.of(
                new Student("Chloe", "Martin", "IB-2", "Computer Science", 8.1),
                new Student("Hiro", "Tanaka", "IB-1", "Information Technology", 7.3)), output);
        try (var pdf = Loader.loadPDF(output.toFile())) {
            String text = new PDFTextStripper().getText(pdf);
            assertTrue(text.contains("Chloe") && text.contains("Hiro"), text);
            assertTrue(text.indexOf("IB-2") < text.indexOf("IB-1"), text);
        }
    }
}
