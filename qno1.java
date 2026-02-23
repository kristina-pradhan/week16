import java.util.Scanner;

/**
 * Write a description of class qno1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno1
{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        
        String combined = str1.concat(str2);

        System.out.println("Combined string: " + combined);

    
        System.out.print("Enter third string to compare: ");
        String str3 = sc.nextLine();

        
        if (combined.equals(str3)) {
            System.out.println("The combined string is equal to the third string.");
        } else {
            System.out.println("The combined string is NOT equal to the third string.");
        }

        
}
}