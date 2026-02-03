import java.util.*;

class lastdigitSum
{
    public int addLastDigits(int input1, int input2)
    {
        if(input1 < 0)
            input1 = -input1;
        if(input2 < 0)
            input2 = -input2;

        return (input1 % 10) + (input2 % 10);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        lastdigitSum obj = new lastdigitSum();
        int result = obj.addLastDigits(num1, num2);

        System.out.println("Sum of last digits: " + result);
    }
}
