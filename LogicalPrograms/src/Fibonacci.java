import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        if(num<=0)
        {
            System.out.println("Invalid number");
        }
        int a = 0, b = 1;

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= num; i++) {
            System.out.print(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }

        sc.close();
    }
}
