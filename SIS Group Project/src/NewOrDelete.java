import java.util.ArrayList;
import java.util.Scanner;

public class NewOrDelete {
	static Scanner userIntInput = new Scanner(System.in);
	static Scanner userStringInput = new Scanner(System.in);

	static int choice()
	{
		System.out.println("Add or Delete a Student");
		System.out.println();
		System.out.println("1) Add A Student");
		System.out.println("2) Delete A Student");
		System.out.println("3) Return To Menu");
		int selection = userIntInput.nextInt();
		return selection;
	}
	
	public static void addStudent(ArrayList<Student> students)
	{
		String[] classes = {"Biology", "English", "Algebra"};
		int classChoice = 0;
		System.out.println("First name?");
		String firstName = userStringInput.nextLine();
		
		System.out.println("Last name?");
		String lastName = userStringInput.nextLine();
		
		System.out.println("First class?");
		for (int i = 0; i < 3; i++)
			{
				System.out.println((i+1) + ") " + classes[i]);
			}
		classChoice = userIntInput.nextInt();
		String classOne = userStringInput.nextLine();
		System.out.println("Grade in that class?");
		String gradeOne = userStringInput.nextLine().toUpperCase();
		
		System.out.println("Second class?");
		String classTwo = userStringInput.nextLine();
		System.out.println("Grade in that class?");
		String gradeTwo = userStringInput.nextLine().toUpperCase();
		
		System.out.println("Third class?");
		String classThree = userStringInput.nextLine();
		System.out.println("Grade in that class?");
		String gradeThree = userStringInput.nextLine().toUpperCase();
		
		students.add(new Student(firstName, lastName, CalculateGPA.getGPA(gradeOne, gradeTwo, gradeThree), classOne, gradeOne, classTwo, gradeTwo, classThree, gradeThree));
		System.out.println(firstName + " " + lastName + " has been added.");
		
		MainMenu.makeOptions(students);
	}

	public static void deleteStudent(ArrayList<Student> students)
	{
		if (students.isEmpty())
		{
			System.out.println("There are no students to delete.");
			return;
		}

		System.out.println("Select a student to delete:");
		for (int i = 0; i < students.size(); i++)
		{
			System.out.println((i + 1) + ") " + students.get(i).getFirstName() + " " + students.get(i).getLastName());
		}

		int index = userIntInput.nextInt() - 1;

		if (index >= 0 && index < students.size())
		{
			Student removed = students.remove(index);
			System.out.println(removed.getFirstName() + " " + removed.getLastName() + " has been deleted.");
		}
		else
		{
			System.out.println("Invalid selection.");
		}
		
		MainMenu.makeOptions(students);
	}
}