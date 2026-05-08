package com.library.main;

import com.library.models.*;
import com.library.services.LibraryManager;
import java.util.Scanner;
import java.util.List;

public class Main {
    private static LibraryManager manager = new LibraryManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        boolean running = true;

        System.out.println("Welcome to the OOP Library Management System!");

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    manager.displayCatalog();
                    break;
                case "2":
                    addBook();
                    break;
                case "3":
                    searchBook();
                    break;
                case "4":
                    checkoutBook();
                    break;
                case "5":
                    returnBook();
                    break;
                case "6":
                    manager.displayMembers();
                    break;
                case "7":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. View Catalog");
        System.out.println("2. Add New Book");
        System.out.println("3. Search Book");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. View Members");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }

    private static void seedData() {
        manager.addItem(new FictionBook("B001", "The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", "Classic"));
        manager.addItem(new ReferenceBook("R001", "Oxford Dictionary", "Oxford", "9780199571123"));
        manager.addItem(new FictionBook("B002", "1984", "George Orwell", "9780451524935", "Dystopian"));
        
        manager.registerMember(new Student("S101", "Alice Johnson"));
        manager.registerMember(new Librarian("L001", "Bob Smith", "EMP42"));
    }

    private static void addBook() {
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Author: ");
            String author = scanner.nextLine();
            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();
            System.out.print("Is it (1) Fiction or (2) Reference? ");
            String type = scanner.nextLine();

            if (type.equals("1")) {
                System.out.print("Enter Genre: ");
                String genre = scanner.nextLine();
                manager.addItem(new FictionBook(id, title, author, isbn, genre));
            } else {
                manager.addItem(new ReferenceBook(id, title, author, isbn));
            }
            System.out.println("Book added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBook() {
        System.out.print("Search by (1) Title or (2) ISBN? ");
        String type = scanner.nextLine();
        if (type.equals("1")) {
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            List<LibraryItem> results = manager.search(title);
            if (results.isEmpty()) {
                System.out.println("No books found.");
            } else {
                results.forEach(LibraryItem::displayDetails);
            }
        } else {
            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();
            Book book = manager.searchByIsbn(isbn);
            if (book == null) {
                System.out.println("No book found.");
            } else {
                book.displayDetails();
            }
        }
    }

    private static void checkoutBook() {
        System.out.print("Enter Member ID: ");
        String mid = scanner.nextLine();
        System.out.print("Enter Book ID: ");
        String bid = scanner.nextLine();
        System.out.println(manager.checkoutBook(mid, bid));
    }

    private static void returnBook() {
        System.out.print("Enter Member ID: ");
        String mid = scanner.nextLine();
        System.out.print("Enter Book ID: ");
        String bid = scanner.nextLine();
        System.out.println(manager.returnBook(mid, bid));
    }
}
