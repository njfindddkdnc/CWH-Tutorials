package Chapter5_Loops;
import java.util.Scanner;
public class ForLoop {
    static void main() {
        Scanner sc=new Scanner(System.in);
        /*System.out.println("Enter number upto which you want to print first n odd numbers");
        int num=sc.nextInt();
        System.out.println("What you want to print first n odd numbers or first n even numbers?\nif odd press 1 and for even press 0");
        int n=sc.nextInt();
        if(n==1) {
            for (int i = 0; i < num; i++) {
                System.out.println("Your entered first n odd natural numbers is:" + (2 * i + 1));
            }
        }else{
            for(int i=0;i<num;i++){
                System.out.println("Your entered first n even natural numbers is:"+(2*i));
            }
        }*/
        System.out.println("Program to print first n natural numbers using for loop!\nEnter your number of times upto which you want to print first n natural numbers is:");
        int num=sc.nextInt();
        for(int i=num;i>0;i--){
            System.out.printf("Your desirable first %d natural numbers is:%d\n",num,i);
        }


    }
}
