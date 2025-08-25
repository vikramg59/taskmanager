package model;

public class task {
 private int id;
 private String description;

 public task(int id, String description) {
     this.id = id;
     this.description = description;
 }

 public int getId() {
     return id;
 }

 public String getDescription() {
     return description;
 }
}
