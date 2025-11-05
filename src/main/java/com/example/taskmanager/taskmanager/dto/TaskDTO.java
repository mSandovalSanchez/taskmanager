package com.example.taskmanager.taskmanager.dto;


import jakarta.validation.constraints.NotBlank;

public class TaskDTO {
    @NotBlank
    private String title;
    private String description;
    private boolean done;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
