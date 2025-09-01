import java.util.Scanner;

public class Lcm {

    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:- ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number:- ");
        int num2 = sc.nextInt();

        int result = lcm(num1, num2);

        System.out.println("The lcm of "+num1+" and "+num2+ " is "+result);
    }
    
}
