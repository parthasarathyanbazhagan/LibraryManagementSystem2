package LibraryMangementSystem;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();
        StudentDAO studentDAO = new StudentDAO();

        while (true) {
            System.out.println("\n--- Library Management (MySQL + JDBC) ---");
            System.out.println("1. Add Book\n2. Add Student\n3. Issue Book\n4. Return Book\n5. View Books\n6. View Students\n7. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Book ID: "); int bId = sc.nextInt(); sc.nextLine();
                        System.out.print("Title: "); String title = sc.nextLine();
                        System.out.print("Author: "); String author = sc.nextLine();
                        bookDAO.addBook(new Book(bId, title, author));
                        System.out.println("Saved to MySQL!");
                        break;
                    case 2:
                        System.out.print("Student ID: "); int sId = sc.nextInt(); sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        studentDAO.addStudent(new Student(sId, name));
                        System.out.println("Student saved to MySQL!");
                        break;
                    case 3:
                        System.out.print("Book ID: "); int issueBookId = sc.nextInt();
                        System.out.print("Student ID: "); int issueStudentId = sc.nextInt(); sc.nextLine();
                        if (!studentDAO.studentExists(issueStudentId)) {
                            System.out.println("Student ID does not exist!");
                        } else if (bookDAO.issueBook(issueBookId, issueStudentId)) {
                            System.out.println("Book issued successfully!");
                        } else {
                            System.out.println("Book not found or already issued!");
                        }
                        break;
                    case 4:
                        System.out.print("Book ID to return: "); int retId = sc.nextInt(); sc.nextLine();
                        System.out.println(bookDAO.returnBook(retId) ? "Book returned!" : "Invalid return request!");
                        break;
                    case 5:
                        bookDAO.getAllBooks().forEach(System.out::println);
                        break;
                    case 6:
                        studentDAO.getAllStudents().forEach(System.out::println);
                        break;
                    case 7:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}