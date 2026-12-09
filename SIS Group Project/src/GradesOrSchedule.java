import java.util.Scanner;
import java.util.ArrayList;

public class GradesOrSchedule {
	static Scanner userIntInput = new Scanner(System.in);
	static Scanner userStringInput = new Scanner(System.in);
	static int choice()
	{
		System.out.println("Change Student Grades/Schedule");
		System.out.println();
		System.out.println("1) Change Grade");
		System.out.println("2) Switch Classes");
		System.out.println("3) Return to Menu");
		int selection = userIntInput.nextInt();
		return selection;
	}
	
	public static void changeGrade(ArrayList<Student> students)
	{
		System.out.println("Which Student?");
		System.out.println();
		
		for (int i = 1; i < students.size() + 1; i++)
			{
				System.out.println(i + ") " + students.get(i - 1).getFirstName() + " " + students.get(i - 1).getLastName());
			}
		
		int studentChoice = userIntInput.nextInt() - 1;
		
		Student changingStudent = students.get(studentChoice);
		
		System.out.println("In which class do you want to change a grade?");
		System.out.println();
		
		System.out.println("1) " + changingStudent.getClassOne() + changingStudent.getGradeOne());
		System.out.println("2) " + changingStudent.getClassTwo() + changingStudent.getGradeTwo());
		System.out.println("3) " + changingStudent.getClassThree() + changingStudent.getGradeThree());
		
		int classChoice = userIntInput.nextInt();
		String gradeChange = "";
		
		switch (classChoice)
		{
			case 1:
				System.out.println("You are changing the " + changingStudent.getGradeOne() + " in " + changingStudent.getClassOne());
				System.out.println();
				System.out.println("Please enter the new grade.");
				
				gradeChange = userStringInput.nextLine();
				changingStudent.setGradeOne(gradeChange);
				
				System.out.println(changingStudent.getFirstName() + "now has a " + changingStudent.getGradeOne() + " in " + changingStudent.getClassOne());
				System.out.println("");
				break;
				
			case 2:
				System.out.println("You are changing the " + changingStudent.getGradeTwo() + " in " + changingStudent.getClassTwo());
				System.out.println();
				System.out.println("Please enter the new grade.");
				
				gradeChange = userStringInput.nextLine();
				changingStudent.setGradeTwo(gradeChange);
				
				System.out.println(changingStudent.getFirstName() + "now has a " + changingStudent.getGradeTwo() + " in " + changingStudent.getClassTwo());
				System.out.println("");
				break;
				
			case 3:
				System.out.println("You are changing the " + changingStudent.getGradeThree() + " in " + changingStudent.getClassThree());
				System.out.println();
				System.out.println("Please enter the new grade.");
				
				gradeChange = userStringInput.nextLine();
				changingStudent.setGradeThree(gradeChange);
				
				System.out.println(changingStudent.getFirstName() + "now has a " + changingStudent.getGradeThree() + " in " + changingStudent.getClassThree());
				System.out.println("");
				break;
				
		}
		
		changingStudent.setGpa(CalculateGPA.getGPA(changingStudent.getGradeOne(), changingStudent.getGradeTwo(), changingStudent.getGradeThree()));
		
		MainMenu.makeOptions(students);
	}
	
	public static void changeClass(ArrayList<Student> students)
	{
		System.out.println("Which Student?");
		
		for (int i = 1; i < students.size() + 1; i++)
			{
				System.out.println(i + ") " + students.get(i - 1).getFirstName() + " " + students.get(i - 1).getLastName());
			}
		
		int studentChoice = userIntInput.nextInt() - 1;
		
		Student changingStudent = students.get(studentChoice);
		
		System.out.println("Which class do you want to switch?");
		System.out.println("1) " + changingStudent.getClassOne());
		System.out.println("2) " + changingStudent.getClassTwo());
		System.out.println("3) " + changingStudent.getClassThree());
		
		int classChoice = userIntInput.nextInt();
		
		switch (classChoice)
		{
			case 1:
				System.out.print("You are replacing " + changingStudent.getClassOne() + ".");
				System.out.println("What would you like to replace it with?");
				System.out.println("1) " + changingStudent.getClassTwo());
				System.out.println("2) " + changingStudent.getClassThree());
				
				int switchChoice = userIntInput.nextInt();
				
				String tempClass = changingStudent.getClassOne();
				String tempGrade = changingStudent.getGradeOne();
				if (switchChoice == 1)
					{
						changingStudent.setClassOne(changingStudent.getClassTwo());
						changingStudent.setClassTwo(tempClass);
						changingStudent.setGradeOne(changingStudent.getGradeTwo());
						changingStudent.setGradeTwo(tempGrade);
						System.out.println(tempClass + "is now "  + changingStudent.getClassOne());
						System.out.println("");
					}
				else if (switchChoice == 2)
					{
						changingStudent.setClassOne(changingStudent.getClassThree());
						changingStudent.setClassThree(tempClass);
						changingStudent.setGradeOne(changingStudent.getGradeThree());
						changingStudent.setGradeThree(tempGrade);
						System.out.println(tempClass + "is now " + changingStudent.getClassOne());
						System.out.println("");
					}
				break;
				
			case 2:
				System.out.print("You are replacing " + changingStudent.getClassTwo() + ".");
				System.out.println("What would you like to replace it with?");
				System.out.println("1) " + changingStudent.getClassOne());
				System.out.println("2) " + changingStudent.getClassThree());
				
				switchChoice = userIntInput.nextInt();
				
				tempClass = changingStudent.getClassTwo();
				tempGrade = changingStudent.getGradeTwo();
				if (switchChoice == 1)
					{
						changingStudent.setClassTwo(changingStudent.getClassOne());
						changingStudent.setClassOne(tempClass);
						changingStudent.setGradeTwo(changingStudent.getGradeOne());
						changingStudent.setGradeOne(tempGrade);
						System.out.println(tempClass + "is now " + changingStudent.getClassTwo());
						System.out.println("");
					}
				else if (switchChoice == 2)
					{
						changingStudent.setClassTwo(changingStudent.getClassThree());
						changingStudent.setClassThree(tempClass);
						changingStudent.setGradeTwo(changingStudent.getGradeThree());
						changingStudent.setGradeThree(tempGrade);
						System.out.println(tempClass + "is now " + changingStudent.getClassTwo());
						System.out.println("");
					}
				break;
				
			case 3: 
				System.out.print("You are replacing " + changingStudent.getClassThree() + ".");
				System.out.println("What would you like to replace it with?");
				System.out.println("1) " + changingStudent.getClassOne());
				System.out.println("2) " + changingStudent.getClassTwo());
				
				switchChoice = userIntInput.nextInt();
				
				tempClass = changingStudent.getClassThree();
				tempGrade = changingStudent.getGradeThree();
				if (switchChoice == 1)
					{
						changingStudent.setClassThree(changingStudent.getClassOne());
						changingStudent.setClassOne(tempClass);
						changingStudent.setGradeThree(changingStudent.getGradeOne());
						changingStudent.setGradeOne(tempGrade);
						System.out.println(tempClass + "is now " + changingStudent.getClassThree());
						System.out.println("");
					}
				else if (switchChoice == 2)
					{
						changingStudent.setClassThree(changingStudent.getClassTwo());
						changingStudent.setClassTwo(tempClass);
						changingStudent.setGradeThree(changingStudent.getGradeTwo());
						changingStudent.setGradeTwo(tempGrade);
						System.out.println(tempClass + "is now " + changingStudent.getClassThree());
						System.out.println("");
					}
				break;
		}
		
		MainMenu.makeOptions(students);
	}

}
