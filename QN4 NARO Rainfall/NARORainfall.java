import java.util.Random;

public class NARORainfall {
    public static void main(String[] args) {
        Random rand = new Random();
        double[] rainfall = new double[30];
        double total = 0;
        int wetDays = 0;

        System.out.println("Daily Rainfall Readings (mm):");
        
        for (int day = 0; day < 30; day++) {
            rainfall[day] = rand.nextDouble() * 60;  // 0 to 60 mm
            System.out.printf("Day %2d: %.2f mm%n", (day + 1), rainfall[day]);
            
            total += rainfall[day];
            
            if (rainfall[day] > 30) {
                wetDays++;
            }
        }

        double average = total / 30;

        System.out.println("\n=== SUMMARY ===");
        System.out.printf("Total Monthly Rainfall: %.2f mm%n", total);
        System.out.printf("Average Daily Rainfall: %.2f mm%n", average);
        System.out.println("Number of Wet Days (>30mm): " + wetDays);

        // Classification
        if (total <= 300) {
            System.out.println("Month Classification: DRY");
        } else if (total <= 600) {
            System.out.println("Month Classification: NORMAL");
        } else {
            System.out.println("Month Classification: FLOOD-RISK");
        }
    }
}