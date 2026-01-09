import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        initializeBoard();
        playGame();
    }

    // Step 1: Initialize the board
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' '; // Empty cell
            }
        }
    }

    // Step 2-7: Main game loop
    public static void playGame() {
        boolean gameEnded = false;
        Scanner sc = new Scanner(System.in);

        while (!gameEnded) {
            printBoard();
            playerMove(sc);
            gameEnded = checkWinner();

            if (!gameEnded) {
                switchPlayer();
            }
        }

        sc.close();
    }

    // Step 2: Display the board
    public static void printBoard() {
        System.out.println("\nCurrent board:");
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

    // Step 3-4: Take input & place marker
    public static void playerMove(Scanner sc) {
        int row = -1, col = -1;
        boolean validMove = false;

        while (!validMove) {
            System.out.print("\nPlayer " + currentPlayer + ", enter position (1-9): ");
            int pos = sc.nextInt();

            if (pos < 1 || pos > 9) {
                System.out.println("Invalid input! Choose 1-9.");
                continue;
            }

            row = (pos - 1) / 3;
            col = (pos - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = currentPlayer;
                validMove = true;
            } else {
                System.out.println("Position already taken! Choose again.");
            }
        }
    }

    // Step 5: Check win or draw
    public static boolean checkWinner() {
        // Check rows & columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                printBoard();
                System.out.println("\nPlayer " + currentPlayer + " wins!");
                return true;
            }
        }

        // Check diagonals
        if ((board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
            (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)) {
            printBoard();
            System.out.println("\nPlayer " + currentPlayer + " wins!");
            return true;
        }

        // Check draw
        boolean boardFull = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    boardFull = false;
                    break;
                }
            }
        }

        if (boardFull) {
            printBoard();
            System.out.println("\nIt's a draw!");
            return true;
        }

        return false; // Game continues
    }

    // Step 6: Switch player
    public static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
}
