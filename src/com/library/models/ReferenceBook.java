package com.library.models;

public class ReferenceBook extends Book {
    public ReferenceBook(String id, String title, String author, String isbn) {
        super(id, title, author, isbn);
    }

    @Override
    public void displayDetails() {
        System.out.println("[Reference Book - Non-Lendable]");
        super.displayDetails();
    }
}
