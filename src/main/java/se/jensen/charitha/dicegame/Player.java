package se.jensen.charitha.dicegame;
import java.util.Random;

public class Player {
    private String firstName;
    private String lastName;
    private int score = 0;

    public Player (String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getScore() {
        return score;
    }

    public void addToScore(int score) {
        this.score = this.score + score;
    }

   public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public int rollTheDice() {
        Random random = new Random();
        int roll = random.nextInt(1, 7);
        return roll;
    }

}



