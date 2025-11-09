package com.taskmanager;

import java.time.LocalDate;

public class RecurringTask extends Task {

    private int repeatIntervalDays;

    public RecurringTask(String title, String description, LocalDate duedate, TaskPriority priority,
            int repeatIntervalDays) {
        super(title, description, duedate, priority);
        this.repeatIntervalDays = repeatIntervalDays;
    }

    @Override
    public void displayDetails() {
        System.out.println("┌────────────────────────────────┐");
        System.out.println("│        RECURRING TASK          │");
        System.out.println("└────────────────────────────────┘");
        System.out.println(" Title: " + title);
        System.out.println(" Description: " + description);
        System.out.println(" Priority: " + priority);
        System.out.println(" Due Date: " + duedate);
        System.out.println(" Repeat Every: " + repeatIntervalDays + " days");
        System.out.println(" Status: " + status);
        System.out.println(" Created: " + created);

        if (isOverdue()) {
            System.out.println(" ⚠️ WARNING: This task is overdue!");
        }
        System.out.println("--------------------------------");
    }

    @Override
    public void markAsComplete() {
        if (status == TaskStatus.COMPLETED) {
            System.out.println("Task already marked complete!");
        }
        super.markAsComplete();

        duedate = duedate.plusDays(repeatIntervalDays);
        status = TaskStatus.PENDING;
        System.out.println("Task rescheduled for next occurrence on: " + duedate);
    }
}
