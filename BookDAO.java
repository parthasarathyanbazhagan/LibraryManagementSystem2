package LibraryMangementSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books (id, title, author, issued_to) VALUES (?, ?, ?, NULL)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.executeUpdate();
        }
    }

    public boolean issueBook(int bookId, int studentId) throws SQLException {
        // Atomic update: only succeeds if book exists AND is currently unissued
        String sql = "UPDATE books SET issued_to = ? WHERE id = ? AND issued_to IS NULL";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, bookId);
            return ps.executeUpdate() > 0; // returns true if 1 row updated
        }
    }

    public boolean returnBook(int bookId) throws SQLException {
        String sql = "UPDATE books SET issued_to = NULL WHERE id = ? AND issued_to IS NOT NULL";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Book> getAllBooks() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT id, title, author, issued_to FROM books";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author")
                );
                int issuedTo = rs.getInt("issued_to");
                if (!rs.wasNull()) {
                    b.issueTo(issuedTo);
                }
                list.add(b);
            }
        }
        return list;
    }
}