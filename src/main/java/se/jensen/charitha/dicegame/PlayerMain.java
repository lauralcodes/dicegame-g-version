package se.jensen.charitha.dicegame;

import java.util.Scanner;

public class PlayerMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Dice Game!");

        System.out.println("Player 1");
        System.out.println("Enter your first name:");
        String p1FirstName = scanner.nextLine ();

        System.out.println("Enter your last name:");
        String p1LastName = scanner.nextLine ();

        System.out.println("Player 2");
        System.out.println("Enter your first name:");
        String p2FirstName = scanner.nextLine ();

        System.out.println("Enter your last name:");
        String p2LastName = scanner.nextLine ();

        Player player1 = new Player(p1FirstName, p1LastName);
        Player player2 = new Player(p2FirstName, p2LastName);

        System.out.println("Do you want to PLAY or QUIT?");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase ("PLAY")){
            System.out.println("Player 1 first roll");
            int p1FirstRoll =  player1.rollTheDice();
            System.out.println(p1FirstRoll);
            player1.addToScore(p1FirstRoll);

            System.out.println("Player 1 second roll");
            int p1SecondRoll =  player1.rollTheDice();
            System.out.println(p1SecondRoll);
            player1.addToScore(p1SecondRoll);

            System.out.println("Player 2 first roll");
            int p2FirstRoll = player2.rollTheDice();
            System.out.println(p2FirstRoll);
            player2.addToScore(p2FirstRoll);

            System.out.println("Player 2 second roll");
            int p2SecondRoll = player2.rollTheDice();
            System.out.println(p2SecondRoll);
            player2.addToScore(p2SecondRoll);


            System.out.println(player1.getFullName() + " Final Score: "  + player1.getScore());
            System.out.println(player2.getFullName() + " Final Score: "  + player2.getScore());


            if (player1.getScore() > player2.getScore()) {
                System.out.println(player1.getFullName() + " won the dice game!");
            } else if (player1.getScore() == player2.getScore()) {
                System.out.println("The match ended with equal scores");
            } else  {
                System.out.println(player2.getFullName() + " won the dice game!");
            }

        } else if (answer.equalsIgnoreCase("QUIT")){
            System.out.println(" You Quit The Game!");
        } else {
            System.out.println("Invalid input!");

        }


    }
}