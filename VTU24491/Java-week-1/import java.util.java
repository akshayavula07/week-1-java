import java.util.Scanner;

class freqDigit {

    static int mostFrequentDigit(int n) {
        int[] freq = new int[10];

        // Count frequency of each digit
        while (n > 0) {
            freq[n % 10]++;
            n /= 10;
        }

        // Find the digit with the maximum frequency
        int max = 0, digit = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] > max) {
                max = freq[i];
                digit = i;
            }
        }
        return digit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = mostFrequentDigit(num);

        System.out.println("Most frequent digit: " + result);
    }
}
