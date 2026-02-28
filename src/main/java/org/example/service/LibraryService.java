package org.example.service;

import org.example.model.Book;
import org.example.model.User;

import java.util.HashMap;
import java.util.Map;

public class LibraryService {

    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, User> users = new HashMap<>();

    // Add Book
    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    // Register User
    public void registerUser(User user) {
        users.put(user.getId(), user);
    }

    //Borrow Book
    public void borrowBook(int userId, int bookId) {
        Book book = books.get(bookId);
        User user = users.get(userId);

        if(user == null) {
            throw new IllegalArgumentException("User not found");
        }

        if(book == null) {
            throw new IllegalArgumentException("Book not found");
        }

        user.borrowBook(book);
    }

    //return Book
    public void returnBook(int userId, int bookId) {
        Book book = books.get(bookId);
        User user = users.get(userId);

        if(user == null || book == null) {
            throw new IllegalArgumentException("Invalid user or book Id");
        }

        user.returnBook(book);
    }

    //display Book
    public void displayBook() {
        for(Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void displayUser() {
        for(User user : users.values()) {
           System.out.println(user);
        }
    }

}
