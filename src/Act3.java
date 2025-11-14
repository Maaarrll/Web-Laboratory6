import java.util.Scanner;

public class Act3 {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        int [] numbers = new int[5];
        int sum = 0;

        System.out.println("Enter a number");
        for(int i = 0; i < numbers.length; i++){
            System.out.print("Number" + (i + 1) + ":");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        double ave = sum / 5.0;
        System.out.println("The sum of the numbers is: " + sum);
        System.out.println("The average of the numbers is: " + ave);
    }
}
