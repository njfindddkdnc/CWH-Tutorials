package Chapter3_Strings;
import java.util.Scanner;
public class String_Basics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        /*System.out.print("Enter your sentence:");
        String st=sc.nextLine();
        System.out.println(st);
        System.out.print("Enter your word:");
        String st1=sc.next();
        System.out.println(st1);
        System.out.println("Enter your floating point number:");*/
        //Syntax to take a word as input and print it.
        /*System.out.println("Enter your name:");
        String name=sc.next();
        System.out.println(name);*/
        //Syntax to take just a character as input
        /*char ch=sc.next().charAt(0);
        System.out.println(ch);*/
        //different ways to call print statements
        /*System.out.print("Enter your integer:");
        int num=sc.nextInt();
        System.out.printf("Your entered integer is:%d",num);*/
        //code to print input float number in different way by taking input and print that character using printf and format
        /*System.out.print("Enter your number:");
        float f1=sc.nextFloat();
        System.out.printf("Your entered floating number:%8.2f",f1);*/
        //code to print character by taking input and print that character using printf and format
        char ch=sc.next().charAt(0);
        System.out.printf("Your input character is:%c",ch);
    }
}
