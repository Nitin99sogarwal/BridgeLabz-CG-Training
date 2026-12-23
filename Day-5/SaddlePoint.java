// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input


// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output



// Saddle Point: 15 at (Row 3, Col 1)

public class SaddlePoint {
    public static void main(String[] args) {
        int[][] grid = { { 3, 7, 8 }, { 9, 11, 13 }, { 15, 16, 17 } };
        SaddlePoint saddlePointFinder = new SaddlePoint();
        saddlePointFinder.findSaddlePoint(grid);
    }
    public void findSaddlePoint(int[][] grid) {
        int n = grid.length;
        boolean saddlePointFound = false;

        for (int i = 0; i < n; i++) {
            // Find the minimum element in the current row
            int rowMin = grid[i][0];
            int colIndex = 0;
            for (int j = 1; j < n; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    colIndex = j;
                }
            }

            // Check if this minimum element is the maximum in its column
            boolean isSaddlePoint = true;
            for (int k = 0; k < n; k++) {
                if (grid[k][colIndex] > rowMin) {
                    isSaddlePoint = false;
                    break;
                }
            }

            if (isSaddlePoint) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (colIndex + 1) + ")");
                saddlePointFound = true;
                break; // Assuming only one saddle point exists
            }
        }

        if (!saddlePointFound) {
            System.out.println("No Saddle Point found.");
        }
    }
}
