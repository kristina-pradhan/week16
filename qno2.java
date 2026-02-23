
/**
 * Write a description of class qno2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno2
{
 
    public static void main(String[] args) {
        
        
        String text = "   hello world   ";
        String trimmedString = text.trim();
        System.out.println("After trimming:");

        // substring --> trimmedString
        String firstTenChars = trimmedString.substring(0, 10);
        System.out.printf(" first ten characters :" +firstTenChars);
        
        
        String[] words = text.split(" ,"); // -->["hello","world"]
        
        
        for(String word: words)
        {
            System.out.println(word);
        }
        
        
    }
}
