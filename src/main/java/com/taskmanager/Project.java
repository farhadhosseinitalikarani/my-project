package com.taskmanager;

import java.util.*;

public class Project {
    private String name;
    private String description;
    private ArrayList<Task> tasks;

    public Project(String name, String description) {
        this.name = name;
        this.description = description;
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        if (task == null) {
            System.out.println("Cannot add a null task.");
            return;
        }
        tasks.add(task);
        System.out.println("Task added to project.");
    }

    public void removeTask(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("Invalid task title.");
            return;
        }

        boolean found = tasks.removeIf(t -> t.getTitle().equalsIgnoreCase(title.trim()));

        if (found) {
            System.out.println("Task '" + title + "' removed successfully.");
        } else {
            System.out.println("Task not found.");
        }
    }

    public double getCompletionRate() {
        if (tasks.isEmpty()) {
            return 0;
        }
        long completed = tasks.stream().filter(t -> t.getStatus() == TaskStatus.COMPLETED).count();
        return (completed * 100.0) / tasks.size();
    }

    public void displayProjectDetails() {
        System.out.println(" Project: " + name);
        System.out.println(" Description: " + description);
        System.out.println(" Completion: " + String.format("%.1f", getCompletionRate()) + "%");
        System.out.println(" Total Tasks: " + tasks.size());
        System.out.println("--------------------------------------");
    }

    public void showAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println(" No tasks in this project yet.");
            return;
        }

        System.out.println(" All tasks for project: " + name);
        System.out.println("--------------------------------------");
        for (Task task : tasks) {
            task.displaySummary();
        }
        System.out.println("--------------------------------------");
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }
}
