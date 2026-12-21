// 11. University Ending Score & Honors Standing Converter
// Scenario
// At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
// Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
// 1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
// 2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
// Problem Requirement
// Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
// Sample Input


// Marks: 92, 88, 90
// Sample Output


// Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction

import java.util.Scanner;

public class UniversityEndingScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for 3 subjects (out of 100): ");
        System.out.print("Enter marks for Subject 1: ");
        int mark1 = sc.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int mark2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int mark3 = sc.nextInt();
        
        if(mark1 < 0 || mark1 > 100 || mark2 < 0 || mark2 > 100 || mark3 < 0 || mark3 > 100) {
            System.out.println("Invalid marks input. Please enter marks between 0 and 100.");
            return;
        }

        double percentage = (mark1 + mark2 + mark3) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n", percentage, score, standing);
    }
}
