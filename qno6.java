import java.util.Scanner;
/**
 * Write a description of class qno6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno6
{
    public static void main(String[]args)
    {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Enter the initial string");
        String initialString=scanner.nextLine();
        
        StringBuilder sb= new StringBuilder();
        
        for(int i=initialString.length()-1; i>=0; i--)
        {
          sb.append(initialString.charAt(i));
        }
        System.out.println(sb.toString());
    }
}
   


    

