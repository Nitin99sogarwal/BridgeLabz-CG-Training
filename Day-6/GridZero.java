// 6. Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input


// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output


// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]


public class GridZero {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        zeroOutGrid(grid);
        printGrid(grid);
    }

    public static void zeroOutGrid(int[][] grid) {
        boolean[] zeroRows = new boolean[grid.length];
        boolean[] zeroCols = new boolean[grid[0].length];

        // Identify rows and columns containing zeros
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 0) {
                    zeroRows[i] = true;
                    zeroCols[j] = true;
                }
            }
        }

        // Zero out identified rows and columns
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (zeroRows[i] || zeroCols[j]) {
                    grid[i][j] = 0;
                }
            }
        }
    }

    public static void printGrid(int[][] grid) {
        for (int[] row : grid) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}