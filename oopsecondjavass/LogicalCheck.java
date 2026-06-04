import java.util.Scanner;

public class LogicalCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        boolean result = (a + b == c);

        System.out.println("Is third number equal to sum of first two? " + result);

        sc.close();
    }
}