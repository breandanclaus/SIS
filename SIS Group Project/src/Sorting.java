import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Sorting
	{
		public static final String GREEN = "\u001B[32m";
		public static final String YELLOW = "\u001B[33m";
		public static final String RED = "\u001B[31m";
		public static final String RESET = "\u001B[0m";
	static Scanner userIntInput = new Scanner(System.in);
		public static void sortMenu(ArrayList<Student> students)
		{
			int choice = SortStudents.choice();
			if(choice == 1)
				{
					sortName();
					for (Student s : students) 
					{
					    System.out.println(s.getLastName() + ", " + s.getFirstName());
					}
					System.out.println("");
					MainMenu.makeOptions(students);
				}
			else if(choice == 2)
				{
					sortGPA();
					for(Student s : students)
						{
							if (s.getGpa() >= 3)
								{
									System.out.println(GREEN + s.getGpa() + ", " + s.getFirstName() + ", " + s.getLastName() + RESET);
								}
							else if (s.getGpa() < 3 && s.getGpa() >= 2)
								{
									System.out.println(YELLOW + s.getGpa() + ", " + s.getFirstName() + ", " + s.getLastName() + RESET);
								}
							else if (s.getGpa() <= 2)
								{
									System.out.println(RED + s.getGpa() + ", " + s.getFirstName() + ", " + s.getLastName() + RESET);
								}
						}
					System.out.println("");
					MainMenu.makeOptions(students);
				}
			else if(choice == 3)
				{
					sortPeriod();
				}
			backToMenu();
		}
			public static void sortName()
			{
				Collections.sort(GroupProject.students, new NameSorter());
			}
			public static void sortGPA()
			{
				Collections.sort(GroupProject.students, new GPASorter());
			}
			public static void sortPeriod()
				{
				    int period = displayPeriodSorterMenu();
				    
				    if (period < 1 || period > 3)
				    {
				        System.out.println("Invalid period selection.");
				        return;
				    }

				    Collections.sort(GroupProject.students, new periodSorter(period));

				    System.out.println("\nPeriod " + period + " Roster:");
				    for (Student s : GroupProject.students)
				    {
				        String className = "";
				        if (period == 1) className = s.getClassOne();
				        else if (period == 2) className = s.getClassTwo();
				        else if (period == 3) className = s.getClassThree();

				        System.out.println(className + " - " + s.getLastName() + ", " + s.getFirstName());
				    }
				    System.out.println("");
				    MainMenu.makeOptions(GroupProject.students);
				}
			
			
			public static int displayPeriodSorterMenu()
				{
					System.out.println("Which period would you like to see?");
					System.out.println("(1) period 1");
					System.out.println("(2) period 2");
					System.out.println("(3) period 3");
					int selection = userIntInput.nextInt();
					return selection;
				}
			public static void backToMenu()
			{
				System.out.println("Would you like to return to the main menu.");
				System.out.println("(1) Yes");
				System.out.println("(2) No");
				int selection = userIntInput.nextInt();
				if(selection == 1)
					{
						MainMenu.makeOptions(GroupProject.students);
					}
				else if(selection == 2)
					{
						sortMenu(GroupProject.students);
					}
				else
					{
						System.out.println("Invalid selection try again");
						backToMenu();
					}
			}
	}
