
/**
 * Write a description of class CensusProcessor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CensusProcessor
{
    

    // CSV Parsing
    public static Student[] parseCSV(String[] csvData) {

        Student[] students = new Student[csvData.length - 1];

        for (int i = 1; i < csvData.length; i++) {

            String[] f = csvData[i].split(",");

            students[i - 1] = new Student(
                    f[0].trim(),
                    Integer.parseInt(f[1].trim()),
                    f[2].trim(),
                    Integer.parseInt(f[3].trim()),
                    f[4].trim(),
                    f[5].trim()
            );
        }

        return students;
    }

    // Citizenship Validation 
    public static boolean isValidCitizenship(String cit) {

        if (cit.length() != 10) return false;
        if (cit.charAt(2) != '-') return false;

        for (int i = 0; i < 2; i++)
            if (!Character.isDigit(cit.charAt(i)))
                return false;

        for (int i = 3; i < 10; i++)
            if (!Character.isDigit(cit.charAt(i)))
                return false;

        return true;
    }

 
    public static void findBySchool(Student[] students, String school) {
        for (Student s : students) {
            if (s.getSchool().equalsIgnoreCase(school)) {
                System.out.println(s);
            }
        }
    }

    
    public static int countByGrade(Student[] students, int grade) {
        int count = 0;
        for (Student s : students) {
            if (s.getGrade() == grade) count++;
        }
        return count;
    }

    // Average Age
    public static double averageAge(Student[] students) {
        int sum = 0;
        for (Student s : students) sum += s.getAge();
        return (double) sum / students.length;
    }

    // Longest Name
    public static Student findLongestName(Student[] students) {
        Student longest = students[0];
        for (Student s : students) {
            if (s.getName().length() > longest.getName().length())
                longest = s;
        }
        return longest;
    }

   
    public static String generateCensusReport(Student[] students) {

        StringBuilder sb = new StringBuilder();

        int valid = 0;
        for (Student s : students)
            if (isValidCitizenship(s.getCitizenship()))
                valid++;

        sb.append("=== STUDENT CENSUS REPORT ===\n");
        sb.append("Total: " + students.length +
                " | Valid: " + valid +
                " | Invalid: " + (students.length - valid) + "\n\n");

        for (Student s : students) {
            String status = isValidCitizenship(s.getCitizenship())
                    ? "Valid" : "Invalid";

            sb.append(String.format("%s %-25s %s\n",
                    s.getNameInitials(),
                    s.getName(),
                    status));
        }

        sb.append("Average Age: " + averageAge(students));
        sb.append("Longest Name: " +
                findLongestName(students).getName());

        return sb.toString();
    }

   
    public static void main(String[] args) {

        String[] csvData = {
                "Name,Age,School,Grade,Citizenship,Phone",
                "Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012345,9841234567",
                "Sita Kumari Rai,17,Itahari Int. College,11,01-0054321,9807654321",
                "Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
                "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
                "Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
                "Anita Rai,17,ICK College,11,04-002222,981234",
                "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

        Student[] students = parseCSV(csvData);

      
        for (Student s : students)
            System.out.println(s);

        System.out.println();
        System.out.println(generateCensusReport(students));
    }
}
