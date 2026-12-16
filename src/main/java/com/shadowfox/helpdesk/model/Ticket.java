package com.shadowfox.helpdesk.model;

import com.shadowfox.helpdesk.enums.Category;
import com.shadowfox.helpdesk.enums.Priority;
import com.shadowfox.helpdesk.enums.TicketStatus;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    private final int id;
    private final User requester;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String title;
    private String description;
    private Category category;
    private Priority priority;
    private TicketStatus status;

    public Ticket(int id, User requester, String title, String description, Category category, Priority priority) {
        if (id <= 0) throw new IllegalArgumentException("Ticket ID must be positive.");
        this.id = id;
        this.requester = requester;
        updateDetails(title, description);
        setCategory(category);
        setPriority(priority);
        this.status = TicketStatus.OPEN;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = createdAt;
    }
    public void updateDetails(String title, String description) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be empty.");
        if (description == null || description.isBlank()) throw new IllegalArgumentException("Description cannot be empty.");
        this.title = title.trim(); this.description = description.trim(); touch();
    }
    public void setCategory(Category category) {
        if (category == null) throw new IllegalArgumentException("Category is required.");
        this.category = category; touch();
    }
    public void setPriority(Priority priority) {
        if (priority == null) throw new IllegalArgumentException("Priority is required.");
        this.priority = priority; touch();
    }
    public void setStatus(TicketStatus status) {
        if (status == null) throw new IllegalArgumentException("Status is required.");
        this.status = status; touch();
    }
    private void touch() { updatedAt = LocalDateTime.now(); }
    public int getId() { return id; }
    public User getRequester() { return requester; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public Priority getPriority() { return priority; }
    public TicketStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public String getSummary() {
        return String.format("#%-5d | %-24.24s | %-9s | %-11s | %s", id, title, priority, status, requester.getName());
    }
    public String getFormattedDetails() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
        return "\n========== TICKET #" + id + " ==========" +
                "\nTitle       : " + title + "\nDescription : " + description +
                "\nRequester   : " + requester + "\nCategory    : " + category +
                "\nPriority    : " + priority + "\nStatus      : " + status +
                "\nCreated     : " + createdAt.format(f) + "\nLast Updated: " + updatedAt.format(f) +
                "\n================================";
    }
}
