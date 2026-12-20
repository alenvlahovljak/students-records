package ba.unze.demo.model;

import java.util.Objects;

public record Student(String firstName, String lastName, String indexNumber, String major, double average) {
    public Student {
        Objects.requireNonNull(firstName);
        Objects.requireNonNull(lastName);
        Objects.requireNonNull(indexNumber);
        Objects.requireNonNull(major);
        if (average < 6.0 || average > 10.0) {
            throw new IllegalArgumentException("Average must be between 6 and 10.");
        }
    }

    /** Derived value: status is not stored as a model field. */
    public String status() {
        if (average >= 9.0) return "Excellent";
        if (average >= 8.0) return "Very good";
        if (average >= 7.0) return "Good";
        return "Satisfactory";
    }
}
