
import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows for Pascal's Triangle: ");
        int numRows = scanner.nextInt();
        int[][] pascalTriangle = generatePascalTriangle(numRows);

        for(int i=0;i<numRows;i++){
            for(int j=0;j<=i;j++){
                System.out.print(pascalTriangle[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int[][] generatePascalTriangle(int numRows) {
        int[][] triangle = new int[numRows][numRows];

        for (int i = 0; i < numRows; i++) {
            triangle[i][0] = 1; // First element of each row is always 1
            triangle[i][i] = 1; // Last element of each row is always 1

            for (int j = 1; j < i; j++) {
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
            }
        }

        return triangle;
    }
}
