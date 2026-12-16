package model;

import java.util.Random;

public class Dice {
    private Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1;
    }

    public int rollTwoDice() {
        int diceOne = roll();
        int diceTwo = roll();

        return diceOne + diceTwo;
    }
}
