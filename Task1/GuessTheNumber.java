import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class GuessTheNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

    
        final int MIN_RANGE = 1;
        final int MAX_RANGE = 100;
        final int MAX_ATTEMPTS = 7;

        int roundsWon = 0; 

       
        while (true) {
           
            int secretNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n-----------------------------------------");
            System.out.println("I have generated a number between " + MIN_RANGE + " and " + MAX_RANGE + ".");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it. Good luck! ✨");
            System.out.println("-----------------------------------------");

            
            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Attempt " + (attempts + 1) + "/" + MAX_ATTEMPTS + ": Enter your guess ➡️ ");
                
                int userGuess;
                try {
                  
                    userGuess = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("⚠️ Invalid input. Please enter a whole number.");
                    scanner.next(); 
                    continue; 
                }

                attempts++; 

              
                if (userGuess == secretNumber) {
                    System.out.println("🎉 Congratulations! You guessed the correct number: " + secretNumber);
                    guessedCorrectly = true;
                    roundsWon++; 
                    break; 
                } else if (userGuess < secretNumber) {
                    System.out.println("Too low! Try a higher number. 🔼");
                } else {
                    System.out.println("Too high! Try a lower number. 🔽");
                }
            } 

            if (!guessedCorrectly) {
                System.out.println("😥 Game over! You've used all your attempts.");
                System.out.println("The secret number was: " + secretNumber);
            }

           
            System.out.println("\nYour current score: " + roundsWon + " round(s) won.");
            System.out.print("Do you want to play another round? (yes/no): ");
            String playAgain = scanner.next().toLowerCase();

            if (!playAgain.equals("yes")) {
                System.out.println("Thanks for playing! 👋");
                break; 
            }
        }

       
        scanner.close();
    }
}