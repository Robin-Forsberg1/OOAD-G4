package model;

import java.util.Random;

public class Bet {

    private int amount;
    private Random random = new Random();

    private int[] percentages = {10,20,30,40,50};

    public int calculateRandomBet(int balance) {
        if (balance <= 0) {
            throw new IllegalArgumentException(
                    "Saldot måste vara större än 0."
            );
        }

        int index = random.nextInt(percentages.length);
        int percentage = percentages[index];


        amount = Math.max(1, balance * percentage / 100);

        return amount;
    }

    public int getAmount() {
        return amount;
    }


    // ändra så att computer och player lägger in pot och sedan räknas det ut
    public int getPot() {
        return amount * 2;
    }


}
