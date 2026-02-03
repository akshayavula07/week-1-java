import java.util.Scanner;

class uniqDig {

    static int uniqueDigitCount(int n) {
        boolean[] seen = new boolean[10];
        int count = 0;

        while (n > 0) {
            int d = n % 10;
            if (!seen[d]) {
                seen[d] = true;
                count++;
            }
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();  // use long if number can be large

        int result = uniqueDigitCount((int) num); // cast if needed
        System.out.println("Number of unique digits: " + result);
    }
}