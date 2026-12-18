package Chapter1_BasicJava;
import java.util.Scanner;
public class Calc_percentage {
    static void main() {
        System.out.println("Welcome to my percentage calculator program i hope you enjoy it");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 1st subject:");
        float sub1=sc.nextInt();
        System.out.println("Enter marks of 2nd subject:");
        float sub2=sc.nextInt();
        System.out.println("Enter marks of 3rd subject:");
        float sub3=sc.nextInt();
        System.out.println("Enter marks of 4th subject:");
        float sub4=sc.nextInt();
        System.out.println("Enter marks of 5th subject:");
        float sub5=sc.nextInt();
        float totalScore=sub1+sub2+sub3+sub4+sub5;
        System.out.println("Overall marks you scored out of 500 is: "+totalScore);
        System.out.println("Enter maximum marks of one subject");
        float totalMarks=sc.nextFloat();
        double totalPercentage=(totalScore*100)/(totalMarks*5.0d);
        System.out.println("Total percentage you scored is: "+totalPercentage);
    }
}
