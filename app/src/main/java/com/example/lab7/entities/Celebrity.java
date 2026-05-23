package com.example.lab7.entities;

public class Celebrity {
    private int ref;
    private String fullName;
    private String picture;
    private float score;
    private static int internalCount = 0;

    public Celebrity(String fullName, String picture, float score) {
        this.ref = ++internalCount;
        this.fullName = fullName;
        this.picture = picture;
        this.score = score;
    }

    public int getRef() { return ref; }
    public String getFullName() { return fullName; }
    public String getPicture() { return picture; }
    public float getScore() { return score; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPicture(String picture) { this.picture = picture; }
    public void setScore(float score) { this.score = score; }
}
