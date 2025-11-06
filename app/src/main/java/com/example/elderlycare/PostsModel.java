package com.example.elderlycare;

public class PostsModel {
    private final int id;
    private final String title;
    private final String content;
    private final String date;

    public PostsModel(int id, String title, String content, String date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getDate() { return date; }
}