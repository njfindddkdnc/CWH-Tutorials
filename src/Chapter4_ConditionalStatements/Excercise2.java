package Chapter4_ConditionalStatements;
import java.util.Scanner;
import java.util.Random;
public class Excercise2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        Random rand=new Random();
        System.out.println("Welcome to my program system in which we play a game of {Rock,Paper and Scissor}");
        System.out.println("Enter your code for palm sign{1 for Rock,2 for Paper and 3 Scissor}");
        int player=sc.nextInt();
        int computer=rand.nextInt(3)+1;
        if(computer==1){
            System.out.println("Computer palm shape is Rock!");
        }else if(computer==2){
            System.out.println("Computer palm shape is Paper!");
        }else if(computer==3){
            System.out.println("Computer palm shape is Scissor!");
        }
        if((computer==1 && player==3)||(computer==3 && player==1)){
            if(computer==1 && player==3){
                System.out.println("Bad luck!, try hard next time.");
            }else{
                System.out.println("Hurrey!, you win this game.");
            }
        }else if((computer==1 && player==2)||(computer==2 && player==1)){
            if(computer==1 && player==2){
                System.out.println("Hurrey!, you win this game!");
            }else{
                System.out.println("Bad luck!, try hard next time.");
            }
        }else if((computer==2 && player==3)||(computer==3 && player==1)){
            if(computer==2 && player==3){
                System.out.println("Hurrey! you win this game.");
            }else{
                System.out.println("Bad luck! try hard next time.");
            }
        }else{
            System.out.println("Bad luck! try hard next time.");
        }
    }
}