import java.util.Scanner;

public class Act2 {
     public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        int first  = 0;
        int second = 1;
        System.out.print("Enter the number of Terms:");
        int number = scanner.nextInt();

         System.out.print("Fibonacci:" + first + " " + second);
         Fibonacci(number);
    }
    static void Fibonacci(int n){
        int num1 = 0;
        int num2 = 1;

        for(int i = 3; i < n; i++){
            int num3 = num1 + num2;
            System.out.print(" " + num3);
            num1 = num2;
            num2 = num3;

        }

    }
}

