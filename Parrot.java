package com.practice.task;

public class Parrot extends Bird {

    public Parrot() {
        super("Parrot");
    }

    public Parrot(String birdName) {
        super(birdName);
    }

    @Override
    public String getBirdSound() {
        return "Squawking";
    }
}