import java.util.Random;
import java.util.Scanner;  

public class GuessANumber {
    private static int rnd_number;
	
    public static void main(String[] args) {
        // pick a random number
        Random random = new Random();
        rnd_number = random.nextInt(100) + 1;
        System.out.println( "I'm thinking of a number between 1 and 100 (including both).");
        System.out.println( "Can you guess what it is?...");
        makeAGuess();
    }


    private static void makeAGuess(){
	// Create a Scanner object   	 
        Scanner sc = new Scanner(System.in);
        // use hasNextDouble to check if input is numeric, 
        if (sc.hasNextInt()){
            // if so...
            // Read user input
            int guess = sc.nextInt();

            // Compare it with the random number
            if (guess == rnd_number){
                // Let the user know the result of the comparison
                System.out.println("You guessed correct!");
            } else if (guess > rnd_number){
                System.out.println("Too high, try again");
                // Let the user try again by calling this method recursively
                makeAGuess();
            } else if (guess < rnd_number){
                // Help the user by revealing wether the guess was lower or higher than the target number
                System.out.println("Too low, try again");
                makeAGuess();
            }
        } else {
            // if input was not numeric show an error message and call this method recursively
            System.out.println("Input was not a (whole) number, try again");
            makeAGuess();
        }
    }
}