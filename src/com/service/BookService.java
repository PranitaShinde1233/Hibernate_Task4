package com.service;

import com.dao.BookDao;
import com.entity.Book;
import java.util.List;

public class BookService {

    private final BookDao bookDao = new BookDao();

    public void addBook(Book book) {
        bookDao.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookDao.getAllBooks();
    }

    public List<Book> searchByYearRange(int startYear, int endYear) {
        return bookDao.searchByYearRange(startYear, endYear);
    }

    public List<Book> searchByAuthor(String author) {
        return bookDao.searchByAuthor(author);
    }

    public List<Book> searchByTitle(String keyword) {
        return bookDao.searchByTitle(keyword);
    }

    public Book searchByISBN(String isbn) {
        return bookDao.searchByISBN(isbn);
    }

    public void updateBook(Book book) {
        bookDao.updateBook(book);
    }

    public void deleteBook(int bookId) {
        bookDao.deleteBook(bookId);
    }

	public Book getBookById(int id) {
		return bookDao.getBookById(id);
		
	}
}
