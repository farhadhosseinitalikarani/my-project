package com.taskmanager;

import java.time.*;

public abstract class Task {
    protected String title;
    protected String description;
    protected LocalDate duedate;
    protected TaskPriority priority;
    protected TaskStatus status;
    protected LocalDateTime created;

    public Task(String title, String description, LocalDate duedate, TaskPriority priority) {
        this.title = title;
        this.description = description;
        this.duedate = duedate;
        this.priority = priority;
        this.status = TaskStatus.PENDING;
        this.created = LocalDateTime.now();
    }

    public abstract void displayDetails();

    public void markAsComplete() {
        this.status = TaskStatus.COMPLETED;
    }

    public boolean isOverdue() {
        if (duedate == null) {
            return false;
        }
        return LocalDate.now().isAfter(duedate) && status != TaskStatus.COMPLETED;
    }

    public void edit(String newTitle, String newDescription, LocalDate newDueDate, TaskPriority newPriority) {
        this.title = newTitle;
        this.description = newDescription;
        this.duedate = newDueDate;
        this.priority = newPriority;
    }

    public void displaySummary() {
        System.out.println("Title: " + title +
                " | Priority: " + priority +
                " | Status: " + status +
                " | Due: " + duedate);
    }

    public TaskStatus getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }
}
