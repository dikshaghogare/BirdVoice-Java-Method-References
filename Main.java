package com.practice.task;

public class Main {

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Parrot parrot = new Parrot();

        BirdSound birdSound = new BirdSound();

        sparrow.show();
        parrot.show();

        System.out.println("\n***Static Method Reference***");

        birdSound.startSound1(sparrow);
        birdSound.startSound1(parrot);

        System.out.println("\n***Instance Method Reference***");

        birdSound.startSound2(sparrow);
        birdSound.startSound2(parrot);

        System.out.println("\n***Constructor Method Reference***");

        birdSound.startSound3(sparrow);
        birdSound.startSound3(parrot);
    }
}