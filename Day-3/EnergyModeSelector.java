// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// 1. Season Choice: Branch cleanly on 'S' vs 'W'.
// 2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input


// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output


// Season: Summer | Temp: 26 C -> Mode: Eco Cool

import java.util.Scanner;

public class EnergyModeSelector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S for Summer, W for Winter): ");
        char season = sc.nextLine().toUpperCase().charAt(0);
        System.out.print("Enter Room Temperature in Celsius (C): ");
        int temp = sc.nextInt();

        String message = "";

        if(season == 'S') {
            message = (temp>28) ? "High Cool" : (temp>=23) ? "Eco Cool" : "Fan Only";
        } 
        else if(season == 'W') {
            message = (temp<16) ? "High Heat" : (temp<=22) ? "Eco Heat" : "Fan Only";
        } 
        else{
            System.out.println("Invalid season input. Please enter 'S' for Summer or 'W' for Winter.");
            return;
        }
        System.out.print("Season: " + (season == 'S' ? "Summer" : "Winter") + " | Temp: " + temp + " C -> Mode: " + message);
    }
}
