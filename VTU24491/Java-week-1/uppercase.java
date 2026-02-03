import java.util.Scanner;

class uppercase {

    static String secondWordUpper(String str) {
        String[] words = str.split(" ");
        if (words.length < 2) return "LESS";
        return words[1].toUpperCase();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String result = secondWordUpper(sentence);

        System.out.println("Second word in uppercase: " + result);
    }
}