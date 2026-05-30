//This is Task 1 - Number Guessing Game developed using Java.

import java.util.Random;
import java.util.Scanner;
public class project1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        boolean playAgain = true;

        System.out.println("Welcoome to the Number Guessing Game!");

        while(playAgain) {
            int number =  random.nextInt(100) + 1;

            int maxAttempts = 7;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + "attempts to guess it.");

            while(attempts < maxAttempts){

                System.out.print("Enter your guess: ");
                int guess =  sc.nextInt();

                attempts++;

                if(guess == number){
                    System.out.println("Correct you guessed the number.");

                    int roundScore = maxAttempts - attempts + 1;
                    totalScore += roundScore;

                    System.out.println("You earned" + roundScore + "points.");
                    guessedCorrectly = true;
                    break;
                }else if(guess < number){
                    System.out.println("Too low");
                }else{
                    System.out.println("Too High");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));

            }

            if(!guessedCorrectly){
                System.out.println("Game over! The correct number was" + number);
            }


            System.out.println("Total Score: " + totalScore);

            System.out.print("Do you want to play again? (yes/no):");
            String choice = sc.next();

            if(!choice.equalsIgnoreCase("Yes")){
                playAgain = false;
            }

        }
        System.out.println("Thanks for playing!");
        sc.close();
        
    }
    
}
