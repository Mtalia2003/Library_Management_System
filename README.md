# Library Management System (Java OOP)

A console-based Library Management System built in Java to demonstrate the four pillars of Object-Oriented Programming: Abstraction, Encapsulation, Inheritance, and Polymorphism.

## Features
- Manage books (Fiction and Reference)
- Manage members (Students and Librarians)
- Checkout and Return system
- Validation and Lending rules
- Search by Title or ISBN

## How to Run
1. Compile:
   ```bash
   javac -d bin src/com/library/models/*.java src/com/library/services/*.java src/com/library/main/*.java
   ```
2. Run:
   ```bash
   java -cp bin com.library.main.Main
   ```
