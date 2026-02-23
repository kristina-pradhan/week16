
/**
 * Write a description of class qno7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno7
{
    

    public static boolean isValidPhone(String phone)
    {

        String regex = "^(97|98)\\d{8}$";
        
        return phone.matches(regex);
    }

   
    public static void main(String[] args) {
        System.out.println(isValidPhone("9812345678")); // true
        System.out.println(isValidPhone("9712345678")); // true
        System.out.println(isValidPhone("9612345678")); // false
        System.out.println(isValidPhone("98123 5678")); // false
        System.out.println(isValidPhone("981234567"));  // false
    }
        
       
    }

