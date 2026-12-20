package ba.unze.demo.model;

/** Data needed by the UI; no password or password hash belongs here. */
public record User(String username, String fullName, String role) { }
