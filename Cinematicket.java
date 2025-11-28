import java.util.Scanner;

/**
 * Write a description of class Cinematicket here.
 *
 * @author Krispa
 * @version v1.0
 */
public class Cinematicket
{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = scan.nextInt();
        float baseprice;
        float surcharge;
        float discount;
        float festive;
        
        scan.nextLine();
        
        System.out.println("Enter language of movie:");
        String language = scan.nextLine();
        
        System.out.println("Do you have your student ID?");
        String ID = scan.nextLine();
        
        System.out.println("Is it a festival day?");
        String festival = scan.nextLine();
        
        if (age > 0 && age <= 18)
        {
            baseprice = 150;
            
        }
        else if (age > 18 && age <= 65 )
        {
            baseprice = 250;
        }
        else 
        {
            baseprice = 200;
        }
        if (language == "english")
        {
            surcharge = baseprice +100;
        }
        else if (language == "hindi")
        {
            surcharge = baseprice +50;
        }
        else
        {
            surcharge = baseprice;
        }
        if (ID =="yes")
        {
            discount = 0.2f * (surcharge);
        }
        else
        {
            discount = 0;
        }
        if (festival =="yes")
        {
            festive = 1.5f * surcharge;
        }
        else
        {
            festive = 0;
        }
            
        
        float total = surcharge - discount - festive;
        System.out.println("Ticket Price = " + total);
    }
}