package com.zem.capichat;

public class Status {
    private String name;
    private String time;
    private String imageUrl;
    private boolean isMyStatus;

    public Status(String name, String time, String imageUrl, boolean isMyStatus) {
        this.name = name;
        this.time = time;
        this.imageUrl = imageUrl;
        this.isMyStatus = isMyStatus;
    }

    public String getName() { return name; }
    public String getTime() { return time; }
    public String getImageUrl() { return imageUrl; }
    public boolean isMyStatus() { return isMyStatus; }
}