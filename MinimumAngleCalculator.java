import java.util.Scanner;

public class MinimumAngleCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter time in HH:MM format: ");
        String time = sc.next();
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hour_angle = (hour % 12) * 30 + minute * 0.5;
        double minute_angle = minute * 6;

        double angle = Math.abs(hour_angle - minute_angle);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n", time, angle);
    }
}
