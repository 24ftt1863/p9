import java.util.Scanner;
public class TicTacToeWithComputer {
    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe!");
        printBoard();

        while (true) {
            // Player move
            System.out.println("\nPlayer's turn");
            int row, col;
            while (true) {
                System.out.print("Enter a row (0,1 or 2): ");
                row = input.nextInt();
                System.out.print("Enter a column (0,1 or 2): ");
                col = input.nextInt();
                if (row >= 0 && row <= 2 && col >= 0 && col <= 2 && board[row][col] == ' ') {
                    board[row][col] = 'X';
                    break;
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }

            printBoard();
            if (checkWin('X')) {
                System.out.println("Game ended, Player wins!");
                break;
            }
            if (isBoardFull()) {
                System.out.println("Game ended, it's a draw!");
                break;
            }

            // Computer move
            System.out.println("\nComputer's turn...");
            int compRow, compCol;
            while (true) {
                compRow = (int)(Math.random() * 3);
                compCol = (int)(Math.random() * 3);
                if (board[compRow][compCol] == ' ') {
                    board[compRow][compCol] = 'O';
                    break;
                }
            }

            printBoard();
            if (checkWin('O')) {
                System.out.println("Game ended, CPU Win");
                break;
            }
            if (isBoardFull()) {
                System.out.println("Game ended, it's a draw!");
                break;
            }
        }

        input.close();
    }

    public static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static boolean checkWin(char player) {
        // rows & columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player))
                return true;
        }
        // diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player))
            return true;
        return false;
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }
}