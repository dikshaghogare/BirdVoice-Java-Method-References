package com.practice.task;

public class BirdSound {

    // Static Method Reference
    Sound sound1 = Voice::myVoice;

    // Instance Method Reference
    Voice voice = new Voice();
    Sound sound2 = voice::birdVoice;

    // Constructor Method Reference
    Sound sound3 = Voice::new;

    public void startSound1(Bird bird) {
        sound1.printSound(bird.getBirdSound());
    }

    public void startSound2(Bird bird) {
        sound2.printSound(bird.getBirdSound());
    }

    public void startSound3(Bird bird) {
        sound3.printSound(bird.getBirdSound());
    }
}