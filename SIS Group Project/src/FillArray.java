import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FillArray
{
    public static void fillArray(ArrayList<Student> students) throws IOException
    {
        Scanner studentFile = new Scanner(new File("StudentList.txt"));
        
        while (studentFile.hasNextLine())
        {
            String firstName = studentFile.nextLine().trim();
            if (firstName.isEmpty()) continue;
            
            String lastName = studentFile.nextLine().trim();
            String classOne = studentFile.nextLine().trim();
            String gradeOne = studentFile.nextLine().trim();
            String classTwo = studentFile.nextLine().trim();
            String gradeTwo = studentFile.nextLine().trim();
            String classThree = studentFile.nextLine().trim();
            String gradeThree = studentFile.nextLine().trim();
            
            double gpa = CalculateGPA.getGPA(gradeOne, gradeTwo, gradeThree);
            
            students.add(new Student(firstName, lastName, gpa, classOne, classTwo, classThree, gradeOne, gradeTwo, gradeThree));
        }
        studentFile.close();
    }
}