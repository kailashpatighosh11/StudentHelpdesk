package com.shadowfox.helpdesk;

import com.shadowfox.helpdesk.enums.*;
import com.shadowfox.helpdesk.model.*;
import com.shadowfox.helpdesk.service.TicketService;
import com.shadowfox.helpdesk.util.InputValidator;
import java.util.*;

public class Main {
    private static final Scanner IN = new Scanner(System.in);
    private static final TicketService SERVICE = new TicketService();
    public static void main(String[] args) {
        System.out.println("========================================\n       STUDENT HELPDESK SYSTEM\n========================================");
        boolean running = true;
        while (running) {
            menu(); int choice = InputValidator.readIntInRange(IN, "Enter your choice: ", 1, 9);
            try {
                switch (choice) {
                    case 1 -> createTicket(); case 2 -> viewAll(); case 3 -> viewById(); case 4 -> search();
                    case 5 -> updateDetails(); case 6 -> updateCategoryOrPriority(); case 7 -> startWork();
                    case 8 -> resolveOrClose(); case 9 -> { running = false; System.out.println("Goodbye!"); }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) { System.out.println("Operation failed: " + e.getMessage()); }
            if (running) { System.out.println("\nPress Enter to continue..."); IN.nextLine(); }
        }
        IN.close();
    }
    private static void menu() {
        System.out.println("\n--------------- MAIN MENU ---------------\n1. Create a ticket\n2. View all tickets\n3. View ticket by ID\n4. Search tickets\n5. Update ticket title/description\n6. Update category/priority\n7. Mark ticket as In Progress\n8. Resolve or close a ticket\n9. Exit\n-----------------------------------------");
    }
    private static void createTicket() {
        System.out.println("\n--- CREATE TICKET ---");
        User user = new User(InputValidator.readNonEmpty(IN, "Student name: "), InputValidator.readEmail(IN, "Student email: "));
        String title = InputValidator.readNonEmpty(IN, "Ticket title: ");
        String description = InputValidator.readNonEmpty(IN, "Description: ");
        Ticket t = SERVICE.createTicket(user, title, description, chooseCategory(), choosePriority());
        System.out.println("Ticket created successfully! Assigned ID: " + t.getId());
    }
    private static void viewAll() {
        List<Ticket> all = SERVICE.getAllTickets();
        if (all.isEmpty()) { System.out.println("No tickets created yet."); return; }
        System.out.printf("%-7s | %-24s | %-9s | %-11s | %s%n", "ID", "TITLE", "PRIORITY", "STATUS", "REQUESTER");
        System.out.println("-------------------------------------------------------------------------------");
        for (Ticket t : all) System.out.println(t.getSummary());
    }
    private static void viewById() {
        int id = InputValidator.readInt(IN, "Enter ticket ID: ");
        System.out.println(SERVICE.findTicketById(id).map(Ticket::getFormattedDetails).orElse("No ticket found with ID " + id + "."));
    }
    private static void search() {
        String q = InputValidator.readNonEmpty(IN, "Search title, description or student name: ");
        List<Ticket> matches = SERVICE.searchTickets(q);
        if (matches.isEmpty()) System.out.println("No matching tickets found.");
        else for (Ticket t : matches) System.out.println(t.getFormattedDetails());
    }
    private static void updateDetails() {
        int id = InputValidator.readInt(IN, "Enter ticket ID: ");
        SERVICE.updateTicket(id, InputValidator.readNonEmpty(IN, "New title: "), InputValidator.readNonEmpty(IN, "New description: "));
        System.out.println("Ticket updated.");
    }
    private static void updateCategoryOrPriority() {
        int id = InputValidator.readInt(IN, "Enter ticket ID: ");
        System.out.println("1. Update category\n2. Update priority");
        int c = InputValidator.readIntInRange(IN, "Choose: ", 1, 2);
        if (c == 1) SERVICE.updateCategory(id, chooseCategory()); else SERVICE.updatePriority(id, choosePriority());
        System.out.println("Ticket updated.");
    }
    private static void startWork() {
        SERVICE.changeStatus(InputValidator.readInt(IN, "Enter ticket ID: "), TicketStatus.IN_PROGRESS);
        System.out.println("Ticket moved to IN_PROGRESS.");
    }
    private static void resolveOrClose() {
        int id = InputValidator.readInt(IN, "Enter ticket ID: ");
        System.out.println("1. Resolve (In Progress -> Resolved)\n2. Close (Resolved -> Closed)");
        int c = InputValidator.readIntInRange(IN, "Choose: ", 1, 2);
        if (c == 1) SERVICE.resolveTicket(id); else SERVICE.closeTicket(id);
        System.out.println("Ticket status updated.");
    }
    private static Category chooseCategory() {
        Category[] a = Category.values(); System.out.println("Select category:");
        for (int i = 0; i < a.length; i++) System.out.println((i + 1) + ". " + a[i]);
        return a[InputValidator.readIntInRange(IN, "Choice: ", 1, a.length) - 1];
    }
    private static Priority choosePriority() {
        Priority[] a = Priority.values(); System.out.println("Select priority:");
        for (int i = 0; i < a.length; i++) System.out.println((i + 1) + ". " + a[i]);
        return a[InputValidator.readIntInRange(IN, "Choice: ", 1, a.length) - 1];
    }
}
