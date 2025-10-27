package java_core_hw_1;



import java.util.Random;
import java.util.Scanner;

public class appTwo {
    private static final int SIZE = 5;

    public static void main(String[] args) {
        System.out.println("All Set. Get ready to rumble!");
        char[][] board = new char[SIZE][SIZE];
        fillBoard(board);

        Random rnd = new Random();
        int targetRow = rnd.nextInt(SIZE);
        int targetCol = rnd.nextInt(SIZE);

        Scanner sc = new Scanner(System.in);

        while (true) {
            int row = askCoordinate(sc, "рядок");
            int col = askCoordinate(sc, "стовпчик");

            if (row == targetRow && col == targetCol) {
                board[row][col] = 'x';
                printBoard(board);
                System.out.println("You have won!");
                break;
            } else {
                if (board[row][col] == '-') {
                    board[row][col] = '*';
                }
                printBoard(board);
            }
        }

        sc.close();
    }

    private static void fillBoard(char[][] board) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                board[r][c] = '-';
            }
        }
    }

    private static int askCoordinate(Scanner sc, String nameUa) {
        while (true) {
            System.out.print("Введіть " + nameUa + " для стрільби (1-5): ");
            String token = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(token);
                if (value >= 1 && value <= 5) {
                    return value - 1;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Помилка: введіть ціле число від 1 до 5.");
        }
    }

    private static void printBoard(char[][] board) {
        System.out.print("  | ");
        for (int i = 1; i <= SIZE; i++) {
            System.out.print(i);
            if (i < SIZE) System.out.print(" | ");
        }
        System.out.println(" |");
        for (int r = 0; r < SIZE; r++) {
            System.out.print((r + 1) + " | ");
            for (int c = 0; c < SIZE; c++) {
                System.out.print(board[r][c]);
                if (c < SIZE - 1) System.out.print(" | ");
            }
            System.out.println(" |");
        }
    }
}

