import java.util.Scanner;

public class LoanApprove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Credit Score: ");
        double creditScore = sc.nextDouble();
        System.out.print("Enter Annual Income: ");
        double annualIncome = sc.nextDouble();
        System.out.print("Enter Debt: ");
        double debt = sc.nextDouble();
        String loanDecision = (creditScore < 600 ? "Loan Decision: Rejected" : (creditScore >= 600 && creditScore <= 749 && debt <= 35 && annualIncome >= 400000 ? "Loan Decision: Approved (Standard 11.5%)" : (creditScore >= 750 && debt <= 40 ? "Loan Decision: Approved (Prime 9.0%)" : "Manual Review")));
        System.out.println(loanDecision);
    }
}