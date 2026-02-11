import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess = 0;
        int attempts = 0;
        int min = 1;
        int max = 1;
        String difficulty;



        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         NUMBER GUESSING GAME           ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Select a difficulty (easy, medium or hard)");

        difficulty = scanner.nextLine().toLowerCase();
        while(!difficulty.equals("easy") && !difficulty.equals("medium") && !difficulty.equals("hard")) {
            System.out.println("That difficulty is invalid");
            System.out.println("Please enter either 'easy', 'medium' or 'hard'");
            difficulty = scanner.nextLine().toLowerCase();
        }
        switch(difficulty){
            case "easy" -> max = 10;
            case "medium" -> max = 50;
            case "hard" -> max = 100;
            default -> System.exit(1234);
        }
        int randomNumber = random.nextInt(min, max + 1);
        System.out.printf("     Guess a number between %d and %d     \n", min, max);
        System.out.println("          You have 5 guesses             ");
        while(guess != randomNumber) {
            attempts++;
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            if(attempts > 4){
                break;
            }
            if(guess == 0 || guess > max){
                System.out.printf("The number must be in between %d and %d\n", min, max);
            } else if (guess == randomNumber){
                break;
            }
            else if(guess < randomNumber){
                System.out.println("The number is higher");
            }else if(guess > randomNumber){
                System.out.println("The number is lower");
            }
        }

            if(attempts == 1){
                System.out.println("It took you 1 attempt");
            } else if(attempts > 1 && attempts < 6) {
                System.out.println("Your guess is correct, it was " + randomNumber);
                System.out.printf("It took you %d attempts\n", attempts);
            } else {
                System.out.printf("Better luck next time, the number was %d\n", randomNumber);
            }

            switch(attempts){
                case 1 -> System.out.println("You lucky bas..");
                case 2 -> System.out.println("Wow, incredible");
                case 3 -> System.out.println("Nice, really good");
                case 4,5 -> System.out.println("Not bad");
                default -> System.out.println("Damn, you suck");
            }

    }
}