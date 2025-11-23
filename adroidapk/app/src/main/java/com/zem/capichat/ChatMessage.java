package com.zem.capichat;

public class ChatMessage {
    private String message;
    private String senderId;
    private long timestamp;
    private boolean isSent;

    public ChatMessage(String message, String senderId, long timestamp, boolean isSent) {
        this.message = message;
        this.senderId = senderId;
        this.timestamp = timestamp;
        this.isSent = isSent;
    }

    public String getMessage() { return message; }
    public String getSenderId() { return senderId; }
    public long getTimestamp() { return timestamp; }
    public boolean isSent() { return isSent; }
}