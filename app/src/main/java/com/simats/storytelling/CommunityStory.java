package com.simats.storytelling;

public class CommunityStory {
    private String title;
    private String author;
    private int likes;
    private int comments;
    private int thumbnail;

    public CommunityStory(String title, String author, int likes, int comments, int thumbnail) {
        this.title = title;
        this.author = author;
        this.likes = likes;
        this.comments = comments;
        this.thumbnail = thumbnail;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getLikes() {
        return likes;
    }

    public int getComments() {
        return comments;
    }

    public int getThumbnail() {
        return thumbnail;
    }
}
