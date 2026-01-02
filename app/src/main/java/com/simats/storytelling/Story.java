package com.simats.storytelling;

public class Story {
    private String title;
    private String date;
    private String duration;
    private int thumbnail;

    public Story(String title, String date, String duration, int thumbnail) {
        this.title = title;
        this.date = date;
        this.duration = duration;
        this.thumbnail = thumbnail;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getDuration() {
        return duration;
    }

    public int getThumbnail() {
        return thumbnail;
    }
}
