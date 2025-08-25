package main;

import controller.taskcontroller;
import model.taskmodel;
import view.taskview;

public class taskmain {
    public static void main(String[] args) {
        taskmodel model = new taskmodel();
        taskview view = new taskview();
        taskcontroller controller = new taskcontroller(model, view);

        controller.run();
    }
}
