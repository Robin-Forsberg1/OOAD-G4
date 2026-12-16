package model;

public class HumanPlayer extends Player{

    private int balance;

    public HumanPlayer(String name, int balance) {
        super(name);
        this.balance = balance;
    }

    public int getBalance(){
        return balance;
    }

    public void addBalance(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Beloppet kan inte vara negativt"
            );
        }

        balance += amount;
    }

    public void subtractBalance(int amount) {
        if (amount < 0 || amount > balance) {
            throw new IllegalArgumentException(
                    "Ogiltigt belopp."
            );
        }

        balance -= amount;
    }

    public boolean hasEnoughBalance(int amount) {
        return amount > 0 && balance >= amount;
    }

}
