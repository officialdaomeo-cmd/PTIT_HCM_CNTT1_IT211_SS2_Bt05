package com.bt.bt5ss2.model;

import java.time.LocalDateTime;

public class WishHistory {

    private String type;
    private String content;
    private String status;
    private String message;
    private LocalDateTime createdAt;

    public WishHistory() {
    }

    public WishHistory(String type, String content, String status, String message) {
        this.type = type;
        this.content = content;
        this.status = status;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public String getContent() {
        return content;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}