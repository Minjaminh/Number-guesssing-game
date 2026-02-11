import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess = 0;
        int attempts = 0;
        int min = 1;
        int max = 50;
        int randomNumber = random.nextInt(min, max + 1);

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         NUMBER GUESSING GAME           ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.printf("     Pick a number between %d and %d     \n", min, max);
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
            } else if(attempts > 1 && attempts < 5) {
                System.out.println("Your guess is correct, it was " + randomNumber);
                System.out.printf("It took you %d attempts\n", attempts);
            } else {
                System.out.printf("Better luck next time, the number was %d\n", randomNumber);
            }

            switch(attempts){
                case 1 -> System.out.println("You lucky bas...");
                case 2 -> System.out.println("Wow, incredible");
                case 3 -> System.out.println("Nice, really good");
                case 4 -> System.out.println("Not bad");
                default -> System.out.println("Damn, you suck");
            }

    }
}