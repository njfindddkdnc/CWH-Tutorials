package Chapter1_BasicJava;
import java.util.Scanner;
public class Literals_in_java {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your first number:");
        int num1=sc.nextInt();
        System.out.println("Enter your second number:");
        int num2=sc.nextInt();
        System.out.println("Enter your third number:");
        int num3=sc.nextInt();
        int sum=num1+num2+num3;
        System.out.println("Sum of all three number which is taken as input is:"+sum);
    }
}
