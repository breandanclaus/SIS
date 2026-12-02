import java.util.ArrayList;
import java.io.IOException;
import java.io.File;

public class GroupProject
	{
		public static ArrayList<Student> students = new ArrayList<>();
		public static void main(String[] args) throws IOException
			{
				FillArray.fillArray(students);

				MainMenu.makeOptions(students);
				
				
				
			}

	}
