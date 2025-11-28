import java.util.Scanner;

/**
 * Write a description of class Question11 here.
 *
 * @author Krispa
 * @version v1.0
 */
public class Question11
{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter annual income:");
        float income = scan.nextFloat();
        float tax = 0.0f;
        
        
        if (income<=500000)
        {
            tax = 0.01f * income;
            
        }
        else if (income<=700000)
        {
            tax = 5000 + (0.1f * (income - 500000));
            
        }
        
        else if (income<= 1000000)
        {
            tax = 15000 + (0.2f * (income - 700000));
            
            
        }
        else if (income<= 2000000)
        {
            tax = 35000 + (0.3f * (income - 1000000));
            
            
        }
        else if (income <= 5000000)
        {
            tax = 335000 + (0.36f * (income - 5000000));
        }
        else
        {
            tax = 1135000 + (0.39f * (income - 5000000));
        }
        System.out.println ("Payable amount: Rs." +tax);
    }
}