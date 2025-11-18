/*---------------------------------------------------
Name: Oscar Lopez, Enoc Bernal, Brenda Benitez
COP 2805C - Java Programming 2
Fall 2025 - W 5:30 PM - 8:50 PM
Assignment # 4
Plagiarism Statement
I certify that this assignment is my own work and that I have not
copied in part or whole or otherwise plagiarized the work of other
students, persons, Generative Pre-trained Generators (GPTs) or any other AI tools.
I understand that students involved in academic dishonesty will face
disciplinary sanctions in accordance with the College's Student Rights
and Responsibilities Handbook (https://www.mdc.edu/rightsandresponsibilities)
01234567890123456789012345678901234567890123456789012345678901234567890123456789
----------------------------------------------------------*/
package com.example.mdctechsupport;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.HashSet;

// Represents a support ticket with ID, requester, issue, and priority.
public class Ticket {

    private static final HashSet<Integer> usedIds = new HashSet<>();
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty issue;
    private final SimpleStringProperty priority;

    // Constructs a Ticket object after validating inputs.
    public Ticket(int id, String name, String issue, String priority) {

        if (id < 0)
            throw new IllegalArgumentException("Id can't have negative values");
        if (!Ticket.isIdAvailable(id))
            throw new IllegalArgumentException("The ID number matches a ticket number that is already in queue. Please choose another ID.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name can't be blank or null");
        if(issue == null || issue.isBlank())
            throw new IllegalArgumentException("Description can't be blank. Please summarize the issue.");
        if(!isPriorityValid(priority))
            throw new IllegalArgumentException("Priority has to be one of the following values (low, medium or high)");

        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name.trim());
        this.issue = new SimpleStringProperty(issue.trim());
        this.priority = new SimpleStringProperty(priority.toLowerCase().trim());
        usedIds.add(id);
    }

    // Checks if the given ID is available (not already used).
    public static boolean isIdAvailable(int id) {
        return !usedIds.contains(id);
    }

    // Validates if the priority is one of the accepted values.
    public static boolean isPriorityValid(String priority) {
        if (priority == null)
            return false;

        priority = priority.toLowerCase();
        return (priority.equals("low") || priority.equals("medium") ||
                priority.equals("high"));
    }

    // Returns the numeric ID of the ticket.
    public int getId() {
        return id.get();
    }

    // Property getters used by JavaFX TableView bindings.
    public SimpleIntegerProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public SimpleStringProperty nameProperty() {
        return name;
    }

    public String getIssue() {
        return issue.get();
    }

    public SimpleStringProperty issueProperty() {
        return issue;
    }

    public String getPriority() {
        // Return nicely formatted version
        return priority.get().substring(0, 1).toUpperCase() + priority.get().substring(1);
    }

    public SimpleStringProperty priorityProperty() {
        return new SimpleStringProperty(
                priority.getValue().substring(0, 1).toUpperCase() +
                        priority.getValue().substring(1));
    }

    // String representation of the ticket.
    @Override
    public String toString() {
        return String.format("[#%d] %s - %s (%s)", id.getValue(), name, issue, getPriority());
    }
}
