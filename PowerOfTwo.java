import java.util.Scanner;

public class PowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter power N (0–30): ");
        int n = sc.nextInt();

        if (n < 0 || n >= 31) {
            System.out.println("N must be between 0 and 30.");
            return;
        }

        for (int i = 0; i <= n; i++) {
            System.out.println("2^" + i + " = " + (int)Math.pow(2, i));
        }
    }
}
