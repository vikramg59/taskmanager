package view;
import java.util.List;
import java.util.Scanner;

import model.task;

public class taskview {
    private Scanner scanner;

    public taskview() {
        scanner = new Scanner(System.in);
    }

    public int showMenuAndGetChoice() {
        System.out.println("\nTask Manager");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Delete Task");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String getTaskDescription() {
        System.out.print("Enter task description: ");
        return scanner.nextLine();
    }

    public int getTaskIdToDelete() {
        System.out.print("Enter task ID to delete: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void showTasks(List<task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("Tasks:");
            for (task task : tasks){
                System.out.println(task.getId() + ": " + task.getDescription());
            }
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
