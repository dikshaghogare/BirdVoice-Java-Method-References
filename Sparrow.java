package com.practice.task;

public class Sparrow extends Bird {

    public Sparrow() {
        super("Sparrow");
    }

    public Sparrow(String birdName) {
        super(birdName);
    }

    @Override
    public String getBirdSound() {
        return "Chirping";
    }
}