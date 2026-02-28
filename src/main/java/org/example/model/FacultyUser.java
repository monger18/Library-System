package org.example.model;

public class FacultyUser extends User{

    public FacultyUser(int id, String name) {
        super(id, name);
    }

    @Override
    public int getBorrowLimit() {
        return 5;
    }
}
