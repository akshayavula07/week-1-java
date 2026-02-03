import java.util.Scanner;

public class DigitSumOption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Choose option:");
        System.out.println("1. Sum of Even Digits");
        System.out.println("2. Sum of Odd Digits");
        int option = sc.nextInt();

        int sum = 0;
        int digit;

        while (num > 0) {
            digit = num % 10;

            if (option == 1 && digit % 2 == 0) {
                sum += digit;
            } else if (option == 2 && digit % 2 != 0) {
                sum += digit;
            }

            num = num / 10;
        }

        System.out.println("Result = " + sum);
        sc.close();
    }
}
