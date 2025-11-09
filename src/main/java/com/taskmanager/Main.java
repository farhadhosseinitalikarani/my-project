package com.taskmanager;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            int choice = mainMenu(input);
            switch (choice) {
                case 1 -> manageProjects(manager, input);
                case 2 -> manageTasks(manager, input);
                case 3 -> viewDashboard(manager);
                case 4 -> filterTasks(manager, input);
                case 0 -> {
                    System.out.println("👋 Exiting Task Manager Pro... Goodbye!");
                    input.close();
                    return;
                }
                default -> System.out.println("❌ Invalid option. Try again.");
            }
        }
    }

    private static int mainMenu(Scanner input) {
        System.out.println("\n╔════════ TASK MANAGER PRO ════════╗");
        System.out.println(" 1. 📁 Manage Projects");
        System.out.println(" 2. ✅ Manage Tasks");
        System.out.println(" 3. 📊 View Dashboard");
        System.out.println(" 4. 🔍 Filter/Search Tasks");
        System.out.println(" 0. 🚪 Exit");
        System.out.print("Enter choice: ");
        return input.nextInt();
    }

    // ------------------- Project Menu -------------------
    private static void manageProjects(TaskManager manager, Scanner input) {
        while (true) {
            System.out.println("\n1. ➕ Add Project | 2. 👁️ View Projects | 3. 🗑️ Delete Project | 0. Back");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 -> manager.addProject();
                case 2 -> manager.showAllProjects();
                case 3 -> deleteProject(manager, input);
                case 0 -> {
                    return;
                }
            }
        }
    }

    private static void deleteProject(TaskManager manager, Scanner input) {
        if (manager.getProjects().isEmpty()) {
            System.out.println("📭 No projects!");
            return;
        }
        Project p = selectProject(manager, input);
        if (p != null)
            manager.getProjects().remove(p);
    }

    private static Project selectProject(TaskManager manager, Scanner input) {
        for (int i = 0; i < manager.getProjects().size(); i++)
            System.out.println((i + 1) + ". " + manager.getProjects().get(i).getName());
        System.out.print("Select project: ");
        int idx = input.nextInt() - 1;
        input.nextLine();
        if (idx < 0 || idx >= manager.getProjects().size()) {
            System.out.println("❌ Invalid!");
            return null;
        }
        return manager.getProjects().get(idx);
    }

    // ------------------- Task Menu -------------------
    private static void manageTasks(TaskManager manager, Scanner input) {
        if (manager.getProjects().isEmpty()) {
            System.out.println("📭 Add a project first!");
            return;
        }
        Project project = selectProject(manager, input);
        if (project == null)
            return;

        while (true) {
            System.out.println(
                    "\n1. ➕ Add Task | 2. 👁️ View Tasks | 3. ✏️ Edit | 4. ✅ Complete | 5. 🗑️ Delete | 0. Back");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 -> addTask(project, input);
                case 2 -> project.showAllTasks();
                case 3 -> editTask(project, input);
                case 4 -> completeTask(project, input);
                case 5 -> deleteTask(project, input);
                case 0 -> {
                    return;
                }
            }
        }
    }

    private static Task selectTask(Project project, Scanner input, String action) {
        List<Task> tasks = project.getTasks();
        if (tasks.isEmpty()) {
            System.out.println("📭 No tasks to " + action + "!");
            return null;
        }
        for (int i = 0; i < tasks.size(); i++)
            System.out.println((i + 1) + ". " + tasks.get(i).getTitle() + " [" + tasks.get(i).getStatus() + "]");
        System.out.print("Select task to " + action + ": ");
        int idx = input.nextInt() - 1;
        input.nextLine();
        if (idx < 0 || idx >= tasks.size()) {
            System.out.println("❌ Invalid!");
            return null;
        }
        return tasks.get(idx);
    }

    private static void addTask(Project project, Scanner input) {
        System.out.print("Title: ");
        String title = input.nextLine();
        System.out.print("Description: ");
        String desc = input.nextLine();
        System.out.print("Type (1. Simple, 2. Recurring): ");
        int type = input.nextInt();
        input.nextLine();
        System.out.print("Priority (1. LOW, 2. MEDIUM, 3. HIGH, 4. URGENT): ");
        int prio = input.nextInt();
        input.nextLine();
        System.out.print("Due date (YYYY-MM-DD): ");
        LocalDate due = LocalDate.parse(input.nextLine());
        TaskPriority priority = switch (prio) {
            case 1 -> TaskPriority.LOW;
            case 2 -> TaskPriority.MEDIUM;
            case 3 -> TaskPriority.HIGH;
            case 4 -> TaskPriority.URGENT;
            default -> TaskPriority.MEDIUM;
        };
        Task task = type == 1 ? new SimpleTask(title, desc, due, priority)
                : new RecurringTask(title, desc, due, priority, 7); // default 7 days
        project.addTask(task);
    }

    private static void editTask(Project project, Scanner input) {
        Task task = selectTask(project, input, "edit");
        if (task == null)
            return;
        System.out.print("New title: ");
        String t = input.nextLine();
        System.out.print("New description: ");
        String d = input.nextLine();
        System.out.print("New due date (YYYY-MM-DD): ");
        LocalDate due = LocalDate.parse(input.nextLine());
        task.edit(t, d, due, task.priority);
    }

    private static void completeTask(Project project, Scanner input) {
        Task task = selectTask(project, input, "complete");
        if (task != null)
            task.markAsComplete();
    }

    private static void deleteTask(Project project, Scanner input) {
        Task task = selectTask(project, input, "delete");
        if (task != null)
            project.removeTask(task.getTitle());
    }

    // ------------------- Dashboard -------------------
    private static void viewDashboard(TaskManager manager) {
        int totalProj = manager.getProjects().size();
        int totalTasks = 0, done = 0, low = 0, med = 0, high = 0, urgent = 0;
        for (Project p : manager.getProjects()) {
            for (Task t : p.getTasks()) {
                totalTasks++;
                if (t.getStatus() == TaskStatus.COMPLETED)
                    done++;
                switch (t.priority) {
                    case LOW -> low++;
                    case MEDIUM -> med++;
                    case HIGH -> high++;
                    case URGENT -> urgent++;
                }
            }
        }
        System.out.println("Total Projects: " + totalProj + " | Tasks: " + totalTasks + " | Completed: " + done);
        System.out.println("Priority Breakdown: LOW:" + low + " MED:" + med + " HIGH:" + high + " URGENT:" + urgent);
    }

    // ------------------- Filter -------------------
    private static void filterTasks(TaskManager manager, Scanner input) {
        List<Task> allTasks = manager.getProjects().stream().flatMap(p -> p.getTasks().stream())
                .collect(Collectors.toList());
        System.out.print("Filter by 1.Priority 2.Status: ");
        int choice = input.nextInt();
        input.nextLine();
        if (choice == 1) {
            System.out.print("1.LOW 2.MEDIUM 3.HIGH 4.URGENT: ");
            int p = input.nextInt();
            input.nextLine();
            TaskPriority pr = switch (p) {
                case 1 -> TaskPriority.LOW;
                case 2 -> TaskPriority.MEDIUM;
                case 3 -> TaskPriority.HIGH;
                case 4 -> TaskPriority.URGENT;
                default -> TaskPriority.MEDIUM;
            };
            allTasks.stream().filter(t -> t.priority == pr).forEach(Task::displaySummary);
        } else if (choice == 2) {
            System.out.print("1.PENDING 2.IN_PROGRESS 3.COMPLETED: ");
            int s = input.nextInt();
            input.nextLine();
            TaskStatus st = switch (s) {
                case 1 -> TaskStatus.PENDING;
                case 2 -> TaskStatus.IN_PROGRESS;
                case 3 -> TaskStatus.COMPLETED;
                default -> TaskStatus.PENDING;
            };
            allTasks.stream().filter(t -> t.getStatus() == st).forEach(Task::displaySummary);
        }
    }
}
