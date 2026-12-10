package com.practice.task;

public class Bird {

    private String birdName;

    public Bird() {
        this.birdName = "Bird";
    }

    public Bird(String birdName) {
        this.birdName = birdName;
    }

    public String getBirdName() {
        return birdName;
    }

    public void setBirdName(String birdName) {
        this.birdName = birdName;
    }

    public String getBirdSound() {
        return "Bird is singing";
    }

    public void show() {
        System.out.println(toString());
        System.out.println("Sound: " + getBirdSound());
    }

    @Override
    public String toString() {
        return "Bird Name: " + birdName;
    }
}