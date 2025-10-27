package java_core_hw_2;

import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {
        String[][] schedule = new String[7][2];
        schedule[0][0] = "Sunday";    schedule[0][1] = "do home work";
        schedule[1][0] = "Monday";    schedule[1][1] = "go to courses; watch a film";
        schedule[2][0] = "Tuesday";   schedule[2][1] = "visit friends; read a book";
        schedule[3][0] = "Wednesday"; schedule[3][1] = "go to gym; work on project";
        schedule[4][0] = "Thursday";  schedule[4][1] = "clean apartment; watch news";
        schedule[5][0] = "Friday";    schedule[5][1] = "go to cinema; relax";
        schedule[6][0] = "Saturday";  schedule[6][1] = "shopping; cook dinner";

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Please, input the day of the week:");
            String currentDay = scanner.nextLine().toLowerCase().trim();

            switch (currentDay) {
                case "monday":
                    System.out.println("Your tasks for "+ schedule[1][0] + ": "+ schedule[1][1]);
                    break;
                case "tuesday":
                    System.out.println("Your tasks for "+schedule[2][0] + ": "+ schedule[2][1]);
                    break;
                case "wednesday":
                    System.out.println("Your tasks for "+schedule[3][0] + ": "+ schedule[3][1]);
                    break;
                case "thursday":
                    System.out.println("Your tasks for "+schedule[4][0] + ": "+ schedule[4][1]);
                    break;
                case "friday":
                    System.out.println("Your tasks for "+schedule[5][0] + ": "+ schedule[5][1]);
                    break;
                case "saturday":
                    System.out.println("Your tasks for "+schedule[6][0] + ": "+ schedule[6][1]);
                    break;
                case "sunday":
                    System.out.println("Your tasks for "+schedule[0][0] + ": "+ schedule[0][1]);
                    break;
                case "stop":
                    System.out.println("Program stopped");
                    return;
                default:
                    System.out.println("Wrong day of week. Try again.");
            }
        }
    }
}
