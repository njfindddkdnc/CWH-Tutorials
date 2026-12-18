package Chapter4_ConditionalStatements;
import java.util.Scanner;
public class SwitchStatements {
    static void main() {
        /*Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        if(age>46){
            System.out.println("Although you are eligible for drive but drive according to your own comfortable pace");
        } else if (age>30) {
            System.out.println("Although you are eligible for drive but you should drive as per government regulation");
        }else if(age>20){
            System.out.println("Although you are eligible for drive but you should not get too much excitement and got accident!");
        }else{
            System.out.println("You are not eligible for drive");
        }*/
       Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        /*switch(age){
            case 18:
                System.out.println("You are going to adult!");
                break;
            case 25:
                System.out.println("You are going to get a job!");
                break;
            case 30:
                System.out.println("You are going to married!");
                break;
            case 45:
                System.out.println("You are going to get old so keep going to save some money!");
            default:
                System.out.println("Enjoy your life and keep focus on studies!");
        }*/
        switch(age){
            case 20-> System.out.println("You are going to adult!");
            case 25-> System.out.println("You are going to getting job!");
            case 30-> System.out.println("You are going to getting married!");
            case 45-> System.out.println("You are going to getting old so keep saving large amount of perks for future!");
            default-> System.out.println("Enjoy your life and keep hustling,keep exploring and keep pushing limits!");
        }
    }
}
