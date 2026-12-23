// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// 1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// 2. Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input


// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]

public class Rotate90Degree {
    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        Rotate90Degree rotator = new Rotate90Degree();
        rotator.rotate90Clockwise(grid);
    }

    public void rotate90Clockwise(int[][] grid) {
        int n = grid.length;

        // Step 1: Transpose the matrix (swap rows and columns)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

        // Print the rotated matrix
        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < n; i++) {
            System.out.print("[");
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j]);
                if (j < n - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        
    }
}
