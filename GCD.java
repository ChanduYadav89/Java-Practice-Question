import java.util.Scanner;
public class GCD {

    public static int gcd(int num1, int num2) {
        
        while(num1%num2 != 0) {
           int rem = num1%num2;
           num1 = num2;
           num2 = rem;
        }
        return num2;

    }
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number:- ");
        int first = sc.nextInt();
        System.out.print("Enter the second number:- ");
        int second = sc.nextInt();

        int result = gcd(first, second);

        System.out.println("The GCD of "+first+" and "+second+" is "+result);
    }
    
}
