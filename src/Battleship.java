import java.util.Random;
import java.util.Scanner;

public class Battleship {
    static final int SIZE = 10;
    static final char WATER = '~';
    static final char SHIP = 'S';
    static final char HIT = 'X';
    static final char MISS = 'o';
    static final int SHIPS = 3;

    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    public static void fillBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = WATER;
            }
        }
    }

    public static void printBoard(char[][] board, boolean hideShips) {
        System.out.print("  ");
        for (int j = 0; j < SIZE; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < board.length; i++) {
            System.out.print(i + " ");

            for (int j = 0; j < board[i].length; j++) {
                char cell = board[i][j];
                if (hideShips && cell == SHIP) {
                    cell = WATER;
                }
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    public static int readCoord(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.length() != 1) {
                System.out.println("Enter one digit 0-9.");
                continue;
            }
            char c = input.charAt(0);
            if (c < '0' || c > '9') {
                System.out.println("Only digits 0-9 are allowed.");
                continue;
            }
            return c - '0';
        }
    }

    public static void placePlayerShips(char[][] board) {
        int placed = 0;
        while (placed < SHIPS) {
            System.out.println("Place ship " + (placed + 1) + " of " + SHIPS);
            int r = readCoord("ROW: ");
            int c = readCoord("COLUMN: ");

            if (board[r][c] == SHIP) {
                System.out.println("There is already has ship");
                continue;
            }
            board[r][c] = SHIP;
            placed++;
            System.out.println("Ship succsesfully placed");
        }
    }

    public static void computerShips(char[][] board) {
        int placed = 0;
        while (placed < SHIPS) {
            int r = rnd.nextInt(SIZE);
            int c = rnd.nextInt(SIZE);

            if (board[r][c] == SHIP) {
                continue;
            }
            board[r][c] = SHIP;
            placed++;
        }
    }

    public static boolean alreadyShot(char[][] board, int r, int c) {
        return board[r][c] == HIT || board[r][c] == MISS;
    }

    public static boolean playerTurn(char[][] computerBoard) {
        while (true) {
            int r = readCoord("Your shot - ROW: ");
            int c = readCoord("Your shot - COLUMN: ");

            if (alreadyShot(computerBoard, r, c)) {
                System.out.println("You already shot there.");
                continue;
            } else if (computerBoard[r][c] == SHIP) {
                computerBoard[r][c] = HIT;
                System.out.println("HIT");
                return true;
            } else {
                computerBoard[r][c] = MISS;
                System.out.println("MISS");
                return false;
            }
        }
    }

    public static boolean computerTurn(char[][] playerBoard) {

        while (true) {
            int r = rnd.nextInt(SIZE);
            int c = rnd.nextInt(SIZE);


            if (alreadyShot(playerBoard, r, c)) {
                continue;
            }
            System.out.println("Computer shot - ROW: " + r);
            System.out.println("Computer shot - COLUMN: " + c);

            if (playerBoard[r][c] == SHIP) {
                playerBoard[r][c] = HIT;
                System.out.println("HIT");
                return true;
            } else {
                playerBoard[r][c] = MISS;
                System.out.println("MISS");
                return false;
            }
        }
    }


    public static void main(String[] args) {
        char[][] playerBoard = new char[SIZE][SIZE];
        char[][] computerBoard = new char[SIZE][SIZE];

        fillBoard(playerBoard);
        fillBoard(computerBoard);

        placePlayerShips(playerBoard);
        computerShips(computerBoard);

        int playerShipsLeft = SHIPS;
        int computerShipsLeft = SHIPS;
        int playerShots = 0;
        int computerShots = 0;

        while (true) {
            System.out.println("Your board: ");
            printBoard(playerBoard, false);
            System.out.println("Computer board: ");
            printBoard(computerBoard, true);
            System.out.println("Your ships left: " + playerShipsLeft);
            System.out.println("Computer shipd left: " + computerShipsLeft);

            if (playerTurn(computerBoard)) {
                computerShipsLeft--;
            }
            playerShots++;
            if (computerShipsLeft == 0) {
                System.out.println("You win!");
                break;
            }

            if (computerTurn(playerBoard)) {
                playerShipsLeft--;
            }
            computerShots++;
            if (playerShipsLeft == 0) {
                System.out.println("Computer wins!");
                break;
            }
        }
        System.out.println("Player board: ");
        printBoard(playerBoard, false);
        System.out.println("Computer board: ");
        printBoard(computerBoard, false);

        System.out.println("Your shots: " + playerShots);
        System.out.println("Computer shots: " + computerShots);
    }
}
