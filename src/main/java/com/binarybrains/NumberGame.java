package com.binarybrains;
import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int totalRounds = 0;
        int roundsWon = 0;
        int bestAttempts = Integer.MAX_VALUE;

        System.out.println("=== Number Game ===");
        System.out.println("Guess the number between 1 and 100");
        System.out.println("You get 7 attempts per round");
        System.out.println();

        String choice = "yes";

        while (choice.equals("yes") || choice.equals("y")) {

            totalRounds++;
            int secretNum = rd.nextInt(100) + 1;
            int attemptsLeft = 7;
            boolean won = false;

            System.out.println("--- Round " + totalRounds + " ---");
            System.out.println("I picked a number, go ahead and guess!");
            System.out.println();

            while (attemptsLeft > 0) {

                int used = 7 - attemptsLeft + 1;
                System.out.print("Attempt " + used + "/7 - Enter your guess: ");


                while (!sc.hasNextInt()) {
                    System.out.print("Please enter a valid number: ");
                    sc.next();
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100 only!");
                    continue;
                }

                attemptsLeft--;

                if (guess == secretNum) {
                    int taken = 7 - attemptsLeft;
                    won = true;
                    roundsWon++;


                    if (taken < bestAttempts) {
                        bestAttempts = taken;
                    }

                    System.out.println("Correct! You got it in " + taken + " attempt(s).");
                    break;

                } else if (guess < secretNum) {
                    System.out.println("Too low! " + attemptsLeft + " attempt(s) left.");
                } else {
                    System.out.println("Too high! " + attemptsLeft + " attempt(s) left.");
                }

                if (attemptsLeft == 0) {
                    System.out.println("Out of attempts! The number was: " + secretNum);
                }
            }


            System.out.println();
            System.out.println("--- Scoreboard ---");
            System.out.println("Rounds played : " + totalRounds);
            System.out.println("Rounds won    : " + roundsWon);
            if (bestAttempts != Integer.MAX_VALUE) {
                System.out.println("Best attempt  : " + bestAttempts);
            }
            System.out.println();

            System.out.print("Play again? (yes / no): ");
            choice = sc.next().trim().toLowerCase();
        }


        System.out.println();
        System.out.println("=== Game Over ===");
        System.out.println("Total rounds : " + totalRounds);
        System.out.println("Rounds won   : " + roundsWon);
        if (bestAttempts != Integer.MAX_VALUE) {
            System.out.println("Best round   : " + bestAttempts + " attempt(s)");
        }
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
