import java.util.Scanner;

public class StopWatchedProgram {
    // Static variables to store time
    static long startTime;
    static long endTime;

    // Start method
    public static void start() {
        startTime = System.currentTimeMillis();
        System.out.println("Stopwatch started...");
    }

    // Stop method
    public static void stop() {
        endTime = System.currentTimeMillis();
        System.out.println("Stopwatch stopped...");
    }

    // Calculate elapsed time
    public static double getElapsedTime() {
        return (endTime - startTime) / 1000.0; // seconds
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Press ENTER to start the stopwatch...");
        sc.nextLine(); // wait for user

        start();

        System.out.println("Press ENTER to stop the stopwatch...");
        sc.nextLine(); // wait for user

        stop();

        double elapsedTime = getElapsedTime();

        System.out.println("Elapsed Time: " + elapsedTime + " seconds");

        sc.close();
    }
}
