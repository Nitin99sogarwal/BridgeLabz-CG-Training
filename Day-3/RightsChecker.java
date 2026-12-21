// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// 1. Flag Weights: View = 1, Edit = 2, Delete = 4.
// 2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input

// Permission Code: 5
// Sample Output

// Code 5 -> View: Yes | Edit: No | Delete: Yes

import java.util.Scanner;

public class RightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Permission Code (0-7): ");
        int permissionCode = sc.nextInt(); // Example permission code
        if (permissionCode < 0 || permissionCode > 7) {
            System.out.println("Invalid permission code. Please enter a number between 0 and 7.");
            return;
        }

        String viewPermission = (permissionCode & 1) != 0 ? "Yes" : "No";
        String editPermission = (permissionCode & 2) != 0 ? "Yes" : "No";
        String deletePermission = (permissionCode & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + permissionCode + " -> View: " + viewPermission + " | Edit: " + editPermission
                + " | Delete: " + deletePermission);
    }
}
