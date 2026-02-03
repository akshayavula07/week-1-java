// ...existing code...
class Palindromee
{
    // changed code
    public boolean isPalinNum(int input1)
    {
        if (input1 < 0) return false; // treat negatives as non-palindrome

        int temp = input1;
        int rev = 0;

        while (input1 != 0)
        {
            rev = rev * 10 + input1 % 10;
            input1 /= 10;
        }

        return rev == temp;
    }

    public static void main(String[] args)
    {
        int input1 = 121;   // given input

        Palindromee obj = new Palindromee();
        boolean isPal = obj.isPalinNum(input1);

        System.out.println(input1 + (isPal ? " is a palindrome" : " is not a palindrome"));
    }
}