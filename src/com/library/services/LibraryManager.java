package com.library.services;

import com.library.models.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LibraryManager {
    private List<LibraryItem> catalog;
    private List<User> members;

    public LibraryManager() {
        this.catalog = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // Add/Remove Books
    public void addItem(LibraryItem item) {
        catalog.add(item);
    }

    public boolean removeItem(String id) {
        return catalog.removeIf(item -> item.getId().equals(id));
    }

    // Member Management
    public void registerMember(User user) {
        members.add(user);
    }

    // Polymorphism: Method Overloading for Search
    public List<LibraryItem> search(String title) {
        return catalog.stream()
                .filter(item -> item.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());
    }

    public LibraryItem searchById(String id) {
        return catalog.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Specialized search for Books by ISBN
    public Book searchByIsbn(String isbn) {
        for (LibraryItem item : catalog) {
            if (item instanceof Book) {
                Book book = (Book) item;
                if (book.getIsbn().equals(isbn)) {
                    return book;
                }
            }
        }
        return null;
    }

    // Check-out/Return System
    public String checkoutBook(String memberId, String itemId) {
        User member = members.stream()
                .filter(u -> u.getMemberId().equals(memberId))
                .findFirst()
                .orElse(null);

        if (member == null) return "Member not found.";

        LibraryItem item = searchById(itemId);
        if (item == null) return "Item not found.";

        if (item instanceof ReferenceBook) {
            return "Reference books cannot be checked out.";
        }

        if (item instanceof FictionBook) {
            FictionBook book = (FictionBook) item;
            if (!book.isAvailable()) return "Book is already checked out.";
            
            if (member instanceof Student) {
                Student student = (Student) member;
                student.incrementBorrowedCount();
                book.setAvailable(false);
                return "Successfully checked out " + book.getTitle();
            }
        }

        return "Unknown item type.";
    }

    public String returnBook(String memberId, String itemId) {
        User member = members.stream()
                .filter(u -> u.getMemberId().equals(memberId))
                .findFirst()
                .orElse(null);

        if (member == null) return "Member not found.";

        LibraryItem item = searchById(itemId);
        if (item == null) return "Item not found.";

        if (item instanceof Book) {
            Book book = (Book) item;
            if (book.isAvailable()) return "Book was not checked out.";
            
            book.setAvailable(true);
            if (member instanceof Student) {
                ((Student) member).decrementBorrowedCount();
            }
            return "Successfully returned " + book.getTitle();
        }

        return "Invalid operation.";
    }

    // Polymorphism: Using a List<LibraryItem> and iterating
    public void displayCatalog() {
        System.out.println("\n--- Library Catalog ---");
        for (LibraryItem item : catalog) {
            item.displayDetails(); // Polymorphic call
            System.out.println("-----------------------");
        }
    }

    public void displayMembers() {
        System.out.println("\n--- Registered Members ---");
        for (User user : members) {
            user.displayInfo(); // Polymorphic call
            System.out.println("-----------------------");
        }
    }
}
