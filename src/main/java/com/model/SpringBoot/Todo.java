package com.model.SpringBoot;

public class Todo {

    private int id;
    private String title;
    private String status;

    public Todo() {}

    public Todo(int id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
