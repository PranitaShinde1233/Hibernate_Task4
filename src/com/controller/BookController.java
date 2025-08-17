package com.controller;

import com.entity.Book;
import com.service.BookService;
import java.util.List;

public class BookController {

    private final BookService service = new BookService();

    public void addBook(String title, String author, int year, String isbn) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(year);
        book.setIsbn(isbn);
        service.addBook(book);
    }

    public List<Book> searchBooksByYearRange(int start, int end) {
        return service.searchByYearRange(start, end);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return service.searchByAuthor(author);
    }

    public List<Book> searchBooksByTitle(String keyword) {
        return service.searchByTitle(keyword);
    }

    public Book searchBookByISBN(String isbn) {
        return service.searchByISBN(isbn);
    }

    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    public void updateBook(int id, String title, String author, int year, String isbn) {
       
        Book existing = service.getBookById(id);
        if (existing != null) {
            existing.setTitle(title);
            existing.setAuthor(author);
            existing.setPublicationYear(year);
            existing.setIsbn(isbn);

            service.updateBook(existing);
        } else {
            System.out.println("❌ Book not found.");
        }
    }

    public void deleteBook(int id) {
        service.deleteBook(id);
    }
}
