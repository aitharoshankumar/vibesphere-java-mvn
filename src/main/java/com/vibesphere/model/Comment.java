package com.vibesphere.model;

import java.util.Date;

public class Comment {
    private int id;
    private int vibeId;
    private int userId;
    private String text;
    private Date createdAt;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVibeId() { return vibeId; }
    public void setVibeId(int vibeId) { this.vibeId = vibeId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
