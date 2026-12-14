import java.util.Scanner;

public class EightQueens {
    static final int N = 8;
    static int[][] board = new int[N][N];

    // only rows above are filled, so check up, up-left and up-right
    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++)
            if (board[i][col] == 1) return false;
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1) return false;
        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++)
            if (board[i][j] == 1) return false;
        return true;
    }

    static boolean solve(int row) {
        if (row == N) return true;                   // all 8 placed
        for (int col = 0; col < N; col++) {
            if (isSafe(row, col)) {
                board[row][col] = 1;                 // place
                if (solve(row + 1)) return true;
                board[row][col] = 0;                 // backtrack
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Column of the first queen in row 0 (0-7): ");
        int c = sc.nextInt();
        board[0][c] = 1;                             // first queen is given

        if (solve(1)) {
            for (int[] r : board) {
                for (int x : r) System.out.print(x == 1 ? "Q " : ". ");
                System.out.println();
            }
        } else {
            System.out.println("No solution");
        }
    }
}
