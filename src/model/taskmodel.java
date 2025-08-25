package model;

import java.util.ArrayList;
import java.util.List;

public class taskmodel {
 private List<task> tasks;
 private int nextId;

 public taskmodel() {
     tasks = new ArrayList<>();
     nextId = 1;
 }

 public void addTask(String description) {
     tasks.add(new task(nextId++, description));
 }

 public List<task> getTasks() {
     return tasks;
 }

 public boolean deleteTask(int id) {
     return tasks.removeIf(task -> task.getId() == id);
 }
}