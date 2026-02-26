package com.example.Task_3.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class Task {

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    private int id;
    private String title;
    private String description;
    private String status;     // TODO, IN_PROGRESS, DONE
    private String assignee;
    private String priority;   // LOW, MEDIUM, HIGH
//    private LocalDate dueDate;

    public Task() {}

    public Task(int id, String title, String description, String status,
                String assignee, String priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.assignee = assignee;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public int getId()
    {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle()
    {
        return title;
    }
    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}