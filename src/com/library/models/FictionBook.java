package com.library.models;

public class FictionBook extends Book {
    private String genre;

    public FictionBook(String id, String title, String author, String isbn, String genre) {
        super(id, title, author, isbn);
        setGenre(genre);
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre;
    }

    @Override
    public void displayDetails() {
        System.out.println("[Fiction Book - Lendable]");
        super.displayDetails();
        System.out.println("Genre: " + genre);
    }
}
