package ba.unze.demo.service;

import ba.unze.demo.model.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/** In-memory data keeps this lesson focused on the table rather than persistence. */
public final class StudentData {
    private StudentData() { }

    public static ObservableList<Student> sampleStudents() {
        return FXCollections.observableArrayList(
                new Student("Olivia", "Bennett", "IB220001", "Software Engineering", 9.42),
                new Student("Liam", "Carter", "IB220002", "Information Technology", 8.18),
                new Student("Emma", "Collins", "IB220003", "Computer Science", 7.65),
                new Student("Noah", "Davis", "IB220004", "Software Engineering", 6.90),
                new Student("Ava", "Edwards", "IB220005", "Information Technology", 9.12),
                new Student("Ethan", "Foster", "IB220006", "Computer Science", 8.70),
                new Student("Sophia", "Garcia", "IB220007", "Software Engineering", 7.10),
                new Student("Mason", "Hughes", "IB220008", "Information Technology", 6.55),
                new Student("Isabella", "Jones", "IB220009", "Computer Science", 9.80),
                new Student("Lucas", "King", "IB220010", "Software Engineering", 8.05),
                new Student("Mia", "Lewis", "IB220011", "Information Technology", 7.91),
                new Student("James", "Miller", "IB220012", "Computer Science", 6.33),
                new Student("Charlotte", "Nelson", "IB220013", "Software Engineering", 9.03),
                new Student("Benjamin", "Parker", "IB220014", "Information Technology", 8.45),
                new Student("Amelia", "Reed", "IB220015", "Computer Science", 7.25)
        );
    }
}
