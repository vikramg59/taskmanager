package controller;

import model.taskmodel;
import view.taskview;

public class taskcontroller {
    private taskmodel model;
    private taskview view;

    public taskcontroller(taskmodel model, taskview view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = view.showMenuAndGetChoice();
            switch (choice) {
                case 1:
                    String desc = view.getTaskDescription();
                    model.addTask(desc);
                    view.showMessage("Task added successfully!");
                    break;
                case 2:
                    view.showTasks(model.getTasks());
                    break;
                case 3:
                    int id = view.getTaskIdToDelete();
                    boolean deleted = model.deleteTask(id);
                    if (deleted) {
                        view.showMessage("Task deleted successfully!");
                    } else {
                        view.showMessage("Task with ID " + id + " not found.");
                    }
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    view.showMessage("Invalid choice! Try again.");
            }
        }
        view.showMessage("Exiting Task Manager. Goodbye!");
    }
}
