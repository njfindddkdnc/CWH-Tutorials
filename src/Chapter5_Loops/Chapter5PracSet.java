package Chapter5_Loops;
import java.util.Scanner;
public class Chapter5PracSet {
    static void main() {
        //Question 1
        /*System.out.println("Program to print ascetric star in decremental order till n number of time");
        Scanner sc=new Scanner(System.in);
        int no=sc.nextInt();
        for(int a=1;a<=no;a++){
            for(int b=1;b<=a;b++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
        for(int i=no;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }*/
        //Question 2
        /*System.out.println("Program to print first n natural even numbers!");
        System.out.print("Enter your number of times upto which we want to print even numbers:");
        Scanner sc=new Scanner(System.in);
        int noOfTimes=sc.nextInt();
        int sum=0;
        int even=0;
        for(int i=1;i<=noOfTimes;i++){
            even=2*i;
            sum+=even;
        }
        System.out.printf("The sum of first %d natural number is:%d",noOfTimes,sum);*/
        //Question 3
        /*System.out.println("Program to print first n even numbers using while loop!");
        int sum=0;
        int even=0;
        int i=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number of times upto which you desire to print sum of first n even number!");
        int noOfTimes=sc.nextInt();
        while(i<=noOfTimes){
            even=2*i;
            sum+=even;
            i++;
        }
        System.out.printf("The sum of first %d even number is:%d",noOfTimes,sum);*/
        //Question 3
        /*System.out.println("Program to print multiplication table of input number");
        Scanner sc=new Scanner(System.in);
        System.out.print("Program to print multiplication table of given number upto 10");
        int num=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.printf("The multiplication table of %d X %d=%d\n",num,i,num*i);
        }*/
        //Question 4
        /*System.out.println("The program to print multiplication table of 10 in reverse order!");
        for(int i=10;i!=0;i--){
            System.out.printf("The multiplication table of %d in reverse order is:%dX%d=%d\n",10,10,i,10*i);
        }*/
        //Question 5
       /* System.out.println("Program to find factorial of a given number using for loop!");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number of which you want factorial value:");
        int num=sc.nextInt();
        int factorial= 1;
        for(int i=num;i>0;i--) {
            factorial=factorial*i;
        }
        System.out.println("Factorial of your given number is:"+factorial);*/
        //Question 6 using while loop
        /*System.out.println("Welcome to my factorial calculating system using while loop!");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number of which you want factorial value:");
        int num=sc.nextInt();
        int factorial=1;
        int i=1;
        while(i!=num){
            i++;
            factorial*=i;
        }
        System.out.printf("Factorial value of your input number(%d) is:%d",num,factorial);*/
        //Question 7 star printing using while loop
        /*System.out.println("Welcome to my dynamic star printing program using while loop!");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number upto which you want to print * pattern:");
        int noOfTimes=sc.nextInt();
        int i=1;
        int j=1;
        while(i<=noOfTimes){
            while(j<=i){
                System.out.print("*");
                j++;
            }
            System.out.print("\n");
            i++;
        }*/
        /*System.out.println("Program to print sum of any multiple table of given input number!");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number of which you want sum of their multiplication table:");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<=10;i++){
            sum+=num*i;
        }
        System.out.println("The sum of first 10 multiplication of given number:"+sum);*/
        //Question11 program to print sum of first n even numbers using while loop
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to my program which calculate sum of first n even numbers using while loop");
        System.out.print("Enter your number upto which we want sum of first n even numbers:");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum+=2*i;
        }
        System.out.printf("The sum of first %d even number is:%d",num,sum);
    }
}
