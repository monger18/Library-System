package org.example.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private boolean available;

    public Book(int id, String title, String author) {
        this.id  = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow() {
        if(!available) {
            throw new IllegalStateException("Book is already borrowed");
        }

        available = false;
    }

    public void returnBook() {
        available = true;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + (available ? " | Available" : " | Borrowed");
    }
}
