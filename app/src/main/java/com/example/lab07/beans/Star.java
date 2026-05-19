package com.example.lab07.beans;

public class Star {
    private static int counter = 0;

    private final int id;
    private String name;
    private int imageRes;
    private float rating;

    public Star(String name, int imageRes, float rating) {
        this.id = ++counter;
        this.name = name;
        this.imageRes = imageRes;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }
}
