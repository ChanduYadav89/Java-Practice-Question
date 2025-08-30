import java.util.Scanner;
public class Factorial {

    public static int factorials (int num) {
      int fact = 1;

      for(int i=1; i<=num; i++){
        fact *= i;
      }
      return fact;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the calculating factorial");
        System.out.print("Enter the number:- ");
        int a = sc.nextInt();

        int result = factorials(a);
        System.out.println("The Factorial of "+a+" is "+result);
    }
    
}
