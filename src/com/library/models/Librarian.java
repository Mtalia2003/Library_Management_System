package com.library.models;

public class Librarian extends User {
    private String employeeId;

    public Librarian(String memberId, String name, String employeeId) {
        super(memberId, name);
        setEmployeeId(employeeId);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        this.employeeId = employeeId;
    }

    @Override
    public void displayInfo() {
        System.out.println("Librarian: " + getName() + " (ID: " + getMemberId() + ")");
        System.out.println("Employee ID: " + employeeId);
    }
}
