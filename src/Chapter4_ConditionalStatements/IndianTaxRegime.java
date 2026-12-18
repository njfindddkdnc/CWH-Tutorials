package Chapter4_ConditionalStatements;
import java.util.Scanner;
public class IndianTaxRegime {
    static void main() {
        System.out.println("Welcome to Indian tax system in which we can calculate payable tax amount!");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your income(in lakhs):");
        float income=sc.nextFloat();
        float tax=0.0f;
        if(income<=4.0f){
            tax=tax+0;
        }else if(income>4.0f && income<=8.0f){
            tax=tax+(income-4.0f)*0.05f;
        }else if(income>8.0f && income<=12.0f){
            tax=tax+(8.0f-4.0f)*0.05f;
            tax=tax+(income-8.0f)*0.10f;
        }else if(income>12.0f && income<=16.0f){
            tax=tax+(8.0f-4.0f)*0.05f;
            tax=tax+(12.0f-8.0f)*0.10f;
            tax=tax+(income-12.0f)*0.15f;
        }else if(income>16.0f && income<=20.0f){
            tax=tax+(8.0f-4.0f)*0.05f;
            tax=tax+(12.0f-8.0f)*0.10f;
            tax=tax+(20.0f-16.0f)*0.15f;
            tax=tax+(income-15.0f)*0.20f;
        }else if(income>20.0f && income<=24.0f){
            tax=tax+(8.0f-4.0f)*0.05f;
            tax=tax+(12.0f-8.0f)*0.10f;
            tax=tax+(20.0f-16.0f)*0.15f;
            tax+=(24.0f-20.0f)*0.20f;
            tax=tax+(income-24.0f)*0.25f;
        }else if(income>24.0f){
            tax=tax+(8.0f-4.0f)*0.05f;
            tax=tax+(12.0f-8.0f)*0.10f;
            tax=tax+(20.0f-16.0f)*0.15f;
            tax+=(24.0f-20.0f)*0.20f;
            tax=tax+(income-24.0f)*0.30f;
        }
        System.out.println("Your payable income tax on your income is:"+tax);
    }
}
