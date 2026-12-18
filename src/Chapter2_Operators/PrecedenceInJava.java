package Chapter2_Operators;
import java.util.Scanner;
public class PrecedenceInJava {
    static void main() {
        Scanner sc = new Scanner(System.in);
        /* int a=(5*10)-74/2;
        System.out.println(a);*/
        System.out.println("enter b number");
        int b=sc.nextInt();
        System.out.println("enter a number");
        int a=sc.nextInt();
        System.out.println("enter c number");
        int c=sc.nextInt();
        int d=(b*b)-(4*a*c)/(2*a);
        System.out.println("The value of distance d we got is:"+d);
    }
}
