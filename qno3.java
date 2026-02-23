import java.util.Scanner;
/**
 * Write a description of class qno3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno3
{
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
      
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        
        System.out.print("Enter index to retrieve character: ");
        int index = scanner.nextInt();
        scanner.nextLine(); 
        
        if (index >= 0 && index < input.length()) {
            char ch = input.charAt(index);
            System.out.println("Character at index " + index + " is: " + ch);
        } else {
            System.out.println("Invalid index!");
        }
        
        
        System.out.print("Enter a character to find its first occurrence: ");
        char searchChar = scanner.nextLine().charAt(0);
        
        int firstOccurrence = input.indexOf(searchChar);
        if (firstOccurrence != -1) {
            System.out.println("First occurrence of '" + searchChar + 
                               "' is at index: " + firstOccurrence);
        } else {
            System.out.println("Character not found in the string.");
        }
        
        
        System.out.print("Enter a word to search in the string: ");
        String word = scanner.nextLine();
        
        if (input.contains(word)) {
            int wordIndex = input.indexOf(word);
            System.out.println("The word \"" + word + 
                               "\" is found at index: " + wordIndex);
        } else {
            System.out.println("The word is not found in the string.");
        }
        
        
    }
}
