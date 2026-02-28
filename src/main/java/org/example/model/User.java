package org.example.model;

import java.util.ArrayList;
import java.util.List;

public abstract class User {
    protected int id;
    protected String name;
    protected List<Book> borrowedBooks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public abstract int getBorrowLimit();

    public void borrowBook(Book book) {
        if(borrowedBooks.size() >= getBorrowLimit()) {
            throw new IllegalStateException("Borrow limit reached");
        }

        book.borrow();
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        if(!borrowedBooks.contains(book)) {
            throw new IllegalStateException("This user did not borrow this book");
        }

        book.returnBook();
        borrowedBooks.remove(book);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

}
