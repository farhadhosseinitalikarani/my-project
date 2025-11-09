package com.taskmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    private ArrayList<Project> projects = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    public void addProject() {
        System.out.print("Enter project name: ");
        String name = input.nextLine();
        System.out.print("Enter project description: ");
        String description = input.nextLine();

        Project p = new Project(name, description);
        projects.add(p);
        System.out.println("✅ Project '" + name + "' added successfully!");
    }

    public void showAllProjects() {
        if (projects.isEmpty()) {
            System.out.println("📭 No projects available!");
            return;
        }

        for (Project p : projects) {
            p.displayProjectDetails();
        }
    }

    public ArrayList<Project> getProjects() {
        return projects;
    }
}
