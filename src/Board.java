public class Board {
    private char[][] board;

    // Constructor: initialize empty board
    public Board() {
        board = new char[3][3];
        initializeBoard();
    }

    // Initialize the board with empty spaces
    public void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    // Print the current board
    public void printBoard() {
        System.out.println("\nCurrent Board:");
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

    // Place a marker at given position (1-9)
    public boolean placeMarker(int pos, char player) {
        int row = (pos - 1) / 3;
        int col = (pos - 1) % 3;

        if (board[row][col] == ' ') {
            board[row][col] = player;
            return true;
        }
        return false;
    }

    // Check if board is full
    public boolean isFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }

    // Getter for board (used in GameLogic)
    public char[][] getBoard() {
        return board;
    }
}
