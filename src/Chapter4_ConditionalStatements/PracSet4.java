package Chapter4_ConditionalStatements;
import java.util.Scanner;
public class PracSet4 {
    static void main() {
        //Question1
        /*System.out.println("Welcome to my grade calculating system!");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter maximum marks can candidate score in single subject");
        float max=sc.nextFloat();
        System.out.println("Enter marks of first subject:");
        float sub1=sc.nextFloat();
        System.out.println("Enter marks of second subject:");
        float sub2=sc.nextFloat();
        System.out.println("Enter marks of third subject:");
        float sub3=sc.nextFloat();
        float total=sub1+sub2+sub3;
        float totalPrec=(total/max)*100;
        if((sub1/max)*100>=33&&((sub2/max)*100>=33)&&((sub3/max)*100>=33)&&(totalPrec>=40)){
            System.out.println("Hurrey! you passed this exam");
        }
        else{
            System.out.println("Try hard next time!");
        }*/
        //Question2
        System.out.println("Welcome to income tax paid calculating system");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your income by which we can calculate(in Lakhs):");
        float income=sc.nextFloat();
        float tax=0;
        if(income>2.5f && income<=5.0f){
            if(income==5.0f){
                tax=tax+2.5f*0.05f;
                tax=tax+(5.0f-2.5f)*0.05f;
            }else{
                tax=tax+2.5f*0.05f;
                tax=tax+(income-2.5f)*0.2f;
            }
        }else if(income>5.0f && income<=10.0f){
            tax=tax+5.0f*0.05f;
            tax=tax+(income-5.0f)*0.2f;
        }else if(income>10.0f){
            tax=tax+5.0f*0.05f;
            tax=tax+(10.0f-5.0f)*0.2f;
            tax=tax+(income-10.0f)*0.3f;
        }
        System.out.println("Your payable tax is:"+tax);
        //Question4
        /*Scanner sc=new Scanner(System.in);
        System.out.println("Enter your day of week:");
        int day=sc.nextInt();
        switch(day){
            case 1-> System.out.println("It's monday");
            case 2-> System.out.println("It's tuesday");
            case 3-> System.out.println("It's wednesday");
            case 4-> System.out.println("It's thrusday");
            case 5-> System.out.println("It's friday");
            case 6-> System.out.println("It's saturday");
            case 7-> System.out.println("It's sunday");
            default-> System.out.println("Enter valid number");*/
        //Question5
        /*Scanner sc=new Scanner(System.in);
        System.out.println("Enter your year:");
        int year=sc.nextInt();
        if(year%400==0||year%4==0){
            System.out.println("Yes its leap year");
        } else if (year%4!=0) {
            System.out.println("It's not a leap year");
        }
        else{
            System.out.println("Ente valid year");
        }*/

        /*System.out.println("Welcome! this program will find you about whether your link is commercial website,organisation website and Indian website or not");
        Scanner sc=new Scanner(System.in);
        String link=sc.nextLine();
        if(link.endsWith(".com")){
            System.out.println("It's commercial website");
        } else if (link.endsWith(".org")) {
            System.out.println("It's organisation website");
        }else if(link.endsWith(".in")){
            System.out.println("It's Indian website");
        }else{
            System.out.println("Enter valid input");
        }*/
    }
}
