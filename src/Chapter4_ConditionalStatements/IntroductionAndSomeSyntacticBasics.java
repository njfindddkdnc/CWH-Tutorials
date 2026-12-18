package Chapter4_ConditionalStatements;
import java.util.Scanner;
public class IntroductionAndSomeSyntacticBasics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to system which determine are you eligible for drive or not!");
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        boolean cond=(age>=18);
        if(cond==true){
            System.out.println("Yes you can drive!");
        }
        else{
            System.out.println("No you can't drive!");
        }
    }
}
