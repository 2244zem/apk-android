package com.zem.capichat.model;

public class Message {
    private String id;
    private String senderId;
    private String receiverId;  // Tambahkan field ini
    private String content;
    private long timestamp;

    // Constructor tanpa parameter
    public Message() {}

    // Constructor dengan semua parameter
    public Message(String id, String senderId, String receiverId, String content, long timestamp) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timestamp = timestamp;
    }

    // Constructor tanpa receiverId (untuk backward compatibility)
    public Message(String id, String senderId, String content, long timestamp) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = "";  // Default empty
        this.content = content;
        this.timestamp = timestamp;
    }

    // GETTERS AND SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(String receiverId) {
        this.receiverId = receiverId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}