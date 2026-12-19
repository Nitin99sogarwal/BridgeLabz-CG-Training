// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// 1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// 2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input

// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output

// Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00
import java.util.Scanner;

public class HotelTarrif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Room Type (S/D/U): ");
        char roomType = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();
        System.out.print("Is it Peak Season? (Y/N): ");
        char peakSeason = sc.next().toUpperCase().charAt(0);
        System.out.print("Is it a Weekend? (Y/N): ");
        char weekend = sc.next().toUpperCase().charAt(0);
        System.out.print("Include Breakfast? (Y/N): ");
        char breakfast = sc.next().toUpperCase().charAt(0);

        double baseRate = 0;
        switch (roomType) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }
        if (peakSeason == 'Y') {
            baseRate *= 1.25; // Apply 25% peak season uplift
        }
        double nightlyRate = baseRate;
        if (weekend == 'Y') {
            nightlyRate += 500; // Add weekend fee
        }
        if (breakfast == 'Y') {
            nightlyRate += 350; // Add breakfast fee
        }
        double totalBill = nightlyRate * nights;
        System.out.printf("Nightly Rate: Rs %.2f | %d-Night Total: Rs %.2f%n", nightlyRate, nights, totalBill);
        sc.close();
    }
}
