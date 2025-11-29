package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 *
 * @author AdamK
 * 
 * Class holds data and validation
 * 
 * Implementing MVC and Observer design patterns using Task.java and TaskManager.java
 * and later with UI classes
 * 
 */


public class Task {
    
    public enum Priority {
    LOW, MEDIUM, HIGH
    }
    
    private String title;
    private String description;
    private LocalDateTime deadline;
    private Priority priority;
    
    public Task(String title, String description, LocalDateTime deadline, Priority priority) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Title required");

        if (deadline == null)
            throw new IllegalArgumentException("Deadline required");

        this.title = title;
        if(description == null) {
            this.description = "";
        }
        else {
            this.description = description;
        }
        this.deadline = deadline;
        this.priority = priority == null ? Priority.MEDIUM : priority; //if null, set priority to medium
    }
    
    //getters
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public LocalDateTime getDeadline(){
        return deadline;
    }
    public Priority getPriority(){
        return priority;
    }
    
    //setters
    public void setTitle(String newTitle){
        this.title = newTitle;
    }
    
    public void setDescription(String desc){
        this.description = desc;
    }
    
    public void setPriority(Priority newPriority){
        this.priority = newPriority;
    }
}

