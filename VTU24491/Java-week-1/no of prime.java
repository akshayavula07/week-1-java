import java.util.Scanner;
class numofPrimes
{
    // Method to count primes in range and print them
    public int countPrimesInRange(int input1, int input2)
    {
        int count = 0;

        for (int num = input1; num <= input2; num++)
        {
            if (num > 1 && isPrime(num))
            {
                System.out.println(num); // print prime number
                count++;
            }
        }

        return count;
    }

    // Helper method to check if a number is prime
    private boolean isPrime(int n)
    {
        if (n <= 1) return false;

        for (int i = 2; i * i <= n; i++)
        {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // Main method to test
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start of range: ");
        int start = sc.nextInt();

        System.out.print("Enter end of range: ");
        int end = sc.nextInt();

        numofPrimes obj = new numofPrimes();
        int totalPrimes = obj.countPrimesInRange(start, end);

        System.out.println("Total prime numbers: " + totalPrimes);
    }
} 