
package com.joysistvi.s17.activity;

import java.util.Scanner;
import java.util.ArrayList;

public class TodoManager {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    // Input Helper
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    // Display Menu
    public static void showMenu() {
        System.out.println("\n--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    // Add Task
    public static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine();

        tasks.add(task);

        System.out.println("Task added.");
    }

    // View Tasks
    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    // Update Task
    public static void updateTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();

        int number = getInput("Enter task number to update: ");

        if (number >= 1 && number <= tasks.size()) {
            System.out.print("Enter new task: ");
            String newTask = scanner.nextLine();

            tasks.set(number - 1, newTask);

            System.out.println("Task updated.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Remove Task
    public static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();

        int number = getInput("Enter task number to remove: ");

        if (number >= 1 && number <= tasks.size()) {
            tasks.remove(number - 1);

            System.out.println("Task removed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Clear Tasks
    public static void clearTasks() {
        tasks.clear();

        System.out.println("All tasks cleared.");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            showMenu();

            choice = getInput("Enter your choice: ");

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    removeTask();
                    break;

                case 5:
                    clearTasks();
                    break;

                case 0:
                    System.out.println("Exiting TodoManager. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

    }
}
