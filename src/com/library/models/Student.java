package com.library.models;

public class Student extends User {
    private int borrowedBooksCount;
    private static final int MAX_BOOKS = 5;

    public Student(String memberId, String name) {
        super(memberId, name);
        this.borrowedBooksCount = 0;
    }

    public int getBorrowedBooksCount() {
        return borrowedBooksCount;
    }

    public void incrementBorrowedCount() {
        if (borrowedBooksCount < MAX_BOOKS) {
            borrowedBooksCount++;
        }
    }

    public void decrementBorrowedCount() {
        if (borrowedBooksCount > 0) {
            borrowedBooksCount--;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + getName() + " (ID: " + getMemberId() + ")");
        System.out.println("Books borrowed: " + borrowedBooksCount + "/" + MAX_BOOKS);
    }
}
