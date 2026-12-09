import java.util.Scanner;
import java.util.ArrayList;

public class MainMenu {
	static Scanner userIntInput = new Scanner(System.in);
	
	static void makeOptions(ArrayList<Student> students)
	{
		switch (MainMenu.showMenu())
		{
			case 1:
				int choice = NewOrDelete.choice();
				if (choice == 1)
				{
					NewOrDelete.addStudent(students);
				}
				else if (choice == 2)
				{
					NewOrDelete.deleteStudent(students);
				}
				else if (choice == 3)
					{
						makeOptions(students);
					}
				break;

			case 2:
				int scheduleChoice = GradesOrSchedule.choice();
				if (scheduleChoice == 1)
					{
						GradesOrSchedule.changeGrade(students);
					}
				else if (scheduleChoice == 2)
					{
						GradesOrSchedule.changeClass(students);
					}
				else if (scheduleChoice == 3)
					{
						makeOptions(students);
					}
				break;

			case 3:
				Sorting.sortMenu(students);
				break;
		}
	}
	
	static int showMenu()
	{
		System.out.println("What would you like to do");
		System.out.println();
		System.out.println("1) add or delete a student");
		System.out.println("2) change student grades/schedule");
		System.out.println("3) sort students");
		int selection = userIntInput.nextInt();
		return selection;
	}

}
