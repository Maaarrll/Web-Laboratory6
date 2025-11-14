import java.util.Scanner;

public class Act4 {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word:");
        String word = scanner.nextLine();

        String reverse = "";
        int strLength = word.length();

        for (int i = (strLength - 1); i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }

        if(word.toLowerCase().equals(reverse.toLowerCase())){
            System.out.println(word + " is a palindrome!");
        }
        else{
            System.out.println(word + " is not a palindrome!");
        }
    }
}
