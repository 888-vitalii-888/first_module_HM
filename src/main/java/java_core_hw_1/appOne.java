package java_core_hw_1;


import java.util.Random;
import java.util.Scanner;


public class appOne
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secretNumber = random.nextInt(101);
        System.out.println("Let the game begin!");
//        System.out.println("Just for check "+ secretNumber);

        System.out.println("Enter your name");
        String namePlayer = scanner.nextLine();
        int[] numbers = new int[1];
        numbers[0] = secretNumber;
        while(true) {
            System.out.println("Please enter an integer number.");

            if (!scanner.hasNextInt()) {
                System.out.println("Try again!");
                scanner.nextLine();
                continue;
            }

            int playerNum = scanner.nextInt();
            if (playerNum >  numbers[0]) {
                System.out.println("Your number is too big. Please, try again..");
            } else if (playerNum <  numbers[0]) {
                System.out.println("Your number is too small. Please, try again..");
            } else {
                System.out.println("Congratulations, " + namePlayer + "!");
                break;
            }

        }

    }
}
