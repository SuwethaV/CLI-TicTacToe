public class GameLogic {
    private char currentPlayer;

    public GameLogic() {
        currentPlayer = 'X'; // X starts first
    }

    // Switch player after each turn
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Get current player
    public char getCurrentPlayer() {
        return currentPlayer;
    }

    // Check if current player wins
    public boolean checkWinner(Board boardObj) {
        char[][] b = boardObj.getBoard();

        // Check rows & columns
        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == currentPlayer && b[i][1] == currentPlayer && b[i][2] == currentPlayer) ||
                (b[0][i] == currentPlayer && b[1][i] == currentPlayer && b[2][i] == currentPlayer)) {
                return true;
            }
        }

        // Check diagonals
        if ((b[0][0] == currentPlayer && b[1][1] == currentPlayer && b[2][2] == currentPlayer) ||
            (b[0][2] == currentPlayer && b[1][1] == currentPlayer && b[2][0] == currentPlayer)) {
            return true;
        }

        return false; // No winner yet
    }
}
