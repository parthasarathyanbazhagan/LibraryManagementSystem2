package LibraryMangementSystem;

public class Book {
    private final int id;
    private String title;
    private String author;
    private Integer issuedToStudentId; // null if available

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issuedToStudentId = null;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issuedToStudentId != null; }
    public Integer getIssuedToStudentId() { return issuedToStudentId; }

    // Encapsulated state transitions instead of raw setters
    public void issueTo(int studentId) {
        if (isIssued()) {
            throw new IllegalStateException("Book is already issued to Student ID: " + issuedToStudentId);
        }
        this.issuedToStudentId = studentId;
    }

    public void returnBook() {
        if (!isIssued()) {
            throw new IllegalStateException("Book is not currently issued.");
        }
        this.issuedToStudentId = null;
    }

    @Override
    public String toString() {
        String status = isIssued() ? "Issued to Student #" + issuedToStudentId : "Available";
        return String.format("ID: %d | Title: %-20s | Author: %-15s | Status: %s", id, title, author, status);
    }
}