import java.util.Scanner;

public class Sum_Of_Odd_number {

    public static int oddNumber(int n){
        int sum = 0;
        for(int i =1; i<=n; i+=2){
            sum += i;
        }
        return sum;

    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to sum of odd number");
        System.out.print("Enter a number sum of till odd number:- ");

        int num = sc.nextInt();

        int result = oddNumber(num);
        System.out.println("The sum of all odd number of "+num+" is "+result);


    }

   


    }

    


