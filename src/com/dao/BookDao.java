package com.dao;

import com.entity.Book;
import hibernate_config.HibernateConfig;
import org.hibernate.*;
import org.hibernate.criterion.Restrictions;

import java.util.List;

public class BookDao {

    public void addBook(Book book) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(book);
        tx.commit();
        session.close();
    }

    public List<Book> getAllBooks() {
        Session session = HibernateConfig.getSessionFactory().openSession();
        List<Book> books = session.createCriteria(Book.class).list();
        session.close();
        return books;
    }

    public List<Book> searchByYearRange(int startYear, int endYear) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Book.class);
        criteria.add(Restrictions.between("publicationYear", startYear, endYear));
        List<Book> books = criteria.list();
        session.close();
        return books;
    }

    public List<Book> searchByAuthor(String author) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Book.class);
        criteria.add(Restrictions.eq("author", author));
        List<Book> books = criteria.list();
        session.close();
        return books;
    }

    public List<Book> searchByTitle(String keyword) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Book.class);
        criteria.add(Restrictions.ilike("title", "%" + keyword + "%"));
        List<Book> books = criteria.list();
        session.close();
        return books;
    }

    public Book searchByISBN(String isbn) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Book.class);
        criteria.add(Restrictions.eq("isbn", isbn));
        Book book = (Book) criteria.uniqueResult();
        session.close();
        return book;
    }

    public void updateBook(Book book) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(book);
        tx.commit();
        session.close();
    }

    public void deleteBook(int id) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Book book = session.get(Book.class, id);
        if (book != null) {
            session.delete(book);
        }
        tx.commit();
        session.close();
    }

    public Book getBookById(int id) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Book book = session.get(Book.class, id);
        session.close();
        return book;
    }
}
