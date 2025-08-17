package com.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String title;
    private String author;
    private int publicationYear;
    private String isbn;

    private LocalDateTime dateOfCreation;
    private LocalDateTime dateOfModification;

    @PrePersist
    protected void onCreate() {
        dateOfCreation = LocalDateTime.now();
        dateOfModification = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateOfModification = LocalDateTime.now();
    }

    public Book() {}

    public Book(int id, String title, String author, int publicationYear, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isbn = isbn;
    }

    // Getters and Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public LocalDateTime getDateOfCreation() { return dateOfCreation; }
    public LocalDateTime getDateOfModification() { return dateOfModification; }

    @Override
    public String toString() {
        return "Book [id=" + id + ", title=" + title + ", author=" + author + 
               ", publicationYear=" + publicationYear + ", isbn=" + isbn + 
               ", dateOfCreation=" + dateOfCreation + ", dateOfModification=" + dateOfModification + "]";
    }
}
