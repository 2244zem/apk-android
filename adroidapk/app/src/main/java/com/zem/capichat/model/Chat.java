package com.zem.capichat;

public class Chat {
    private String id;
    private String name;
    private String lastMessage;
    private String timestamp;
    private String profileImage;
    private int unreadCount;

    public Chat() {}

    public Chat(String id, String name, String lastMessage, String timestamp, String profileImage) {
        this.id = id;
        this.name = name;
        this.lastMessage = lastMessage;
        this.timestamp = timestamp;
        this.profileImage = profileImage;
        this.unreadCount = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLastMessage() { return lastMessage; }
    public String getTimestamp() { return timestamp; }
    public String getProfileImage() { return profileImage; }
    public int getUnreadCount() { return unreadCount; }

    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public void setUnreadCount(int unreadCount) { this.unreadCount = unreadCount; }
}