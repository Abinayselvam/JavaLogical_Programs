import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CoupanNumber {
    // Function to generate random number between 0 and N-1
    public static int getRandom(int N) {
        return (int) (Math.random() * N);
    }

    // Function to simulate coupon collection
    public static int collectCoupons(int N) {

        Set<Integer> coupons = new HashSet<>();
        int count = 0;

        while (coupons.size() < N) {
            int num = getRandom(N);
            count++;

            coupons.add(num); // Set ensures uniqueness
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of distinct coupons (N): ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Invalid input! Enter positive number.");
            return;
        }

        int totalRandomNumbers = collectCoupons(N);

        System.out.println("Total random numbers needed: " + totalRandomNumbers);

        sc.close();
    }
}

