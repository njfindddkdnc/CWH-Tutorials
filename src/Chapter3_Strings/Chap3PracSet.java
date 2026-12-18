package Chapter3_Strings;
import java.util.Locale;
import java.util.Scanner;
public class Chap3PracSet {
    static void main() {
        //Question1
        Scanner sc=new Scanner(System.in);
        /*System.out.print("Enter your string:");
        String str=sc.nextLine();
        System.out.println(str);
        System.out.print("Converted form of input string is:");
        String lwr=str.toLowerCase();
        System.out.println(lwr);*/
        //Question2
        /*System.out.println("Enter Your string:");
        String str1=sc.nextLine();
        String modifidedString=str1.replace(" ","_");
        System.out.println(modifidedString);*/
        //Question3
        /*String str2="Dear <|name|>, thanks a lot!";
        System.out.println("Enter your name:");
        String name=sc.next();
        str2=str2.replace("<|name|>",name);
        System.out.println(str2);*/
        //Question4
        /*System.out.println("Enter your string:");
        String name=sc.nextLine();
        int findIndex=name.indexOf(" ");
        int findIndex1=name.indexOf("  ");
        System.out.println("Index of double spaces is:"+findIndex);
        System.out.println("Index of triple spaces is:"+findIndex1)*/;
        //Question5
        String letter="Dear Harry,\n\tThis java course is difficult. \n\tmeri gaand phat rahi hai.\n\tBut thanks!";
        System.out.println(letter);

    }
}
