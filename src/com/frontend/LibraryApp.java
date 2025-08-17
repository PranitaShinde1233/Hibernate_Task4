package com.frontend;

import java.util.List;
import java.util.Scanner;
import com.controller.BookController;
import com.entity.Book;

public class LibraryApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final BookController controller = new BookController();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. View All Books");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: addBook(); break;
                case 2: searchBooks(); break;
                case 3: updateBook(); break;
                case 4: deleteBook(); break;
                case 5: viewAll(); break;
                case 6: System.exit(0);
                default: System.out.println("❌ Invalid Choice");
            }
        }
    }

    private static void addBook() {
        System.out.print("Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Author: ");
        String author = sc.nextLine().trim();

        System.out.print("Year: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("ISBN: ");
        String isbn = sc.nextLine().trim();

        controller.addBook(title, author, year, isbn);
        System.out.println("✅ Book Added!");
    }

    private static void searchBooks() {
        System.out.println("1. By Year Range\n2. By Author\n3. By Title/Keyword\n4. By ISBN");
        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                System.out.print("Start Year: ");
                int start = sc.nextInt();
                System.out.print("End Year: ");
                int end = sc.nextInt();
                List<Book> yearBooks = controller.searchBooksByYearRange(start, end);
                yearBooks.forEach(System.out::println);
                break;
            case 2:
                System.out.print("Author Name: ");
                String author = sc.nextLine();
                List<Book> authorBooks = controller.searchBooksByAuthor(author);
                authorBooks.forEach(System.out::println);
                break;
            case 3:
                System.out.print("Keyword: ");
                String keyword = sc.nextLine();
                List<Book> titleBooks = controller.searchBooksByTitle(keyword);
                titleBooks.forEach(System.out::println);
                break;
            case 4:
                System.out.print("ISBN: ");
                String isbn = sc.nextLine();
                Book book = controller.searchBookByISBN(isbn);
                System.out.println(book != null ? book : "❌ Book not found");
                break;
            default:
                System.out.println("❌ Invalid Option");
        }
    }

    private static void updateBook() {
        System.out.print("Enter Book ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Title: ");
        String title = sc.nextLine();
        System.out.print("New Author: ");
        String author = sc.nextLine();
        System.out.print("New Year: ");
        int year = sc.nextInt();
        sc.nextLine();
        System.out.print("New ISBN: ");
        String isbn = sc.nextLine();

        controller.updateBook(id, title, author, year, isbn);
        System.out.println("✅ Book Updated!");
    }

    private static void deleteBook() {
        System.out.print("Enter Book ID to Delete: ");
        int id = sc.nextInt();
        controller.deleteBook(id);
        System.out.println("✅ Book Deleted!");
    }

    private static void viewAll() {
        List<Book> allBooks = controller.getAllBooks();
        if (allBooks.isEmpty()) {
            System.out.println("📚 No books available.");
        } else {
            allBooks.forEach(System.out::println);
        }
    }
}
