package org.example.model;

public class StudentUser extends User {

    public StudentUser(int id, String name) {
        super(id, name);
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }
}
