public class CalculateGPA {

	public static double getGPA(String g1, String g2, String g3)
	{
		double total = gradeToPoints(g1) + gradeToPoints(g2) + gradeToPoints(g3);
		return Math.round((total / 3.0) * 100.0) / 100.0;
	}
	

	private static double gradeToPoints(String grade)
	{
		switch (grade.toUpperCase())
		{
			case "A+":
			case "A":  return 4.0;
			case "A-": return 3.7;
			case "B+": return 3.3;
			case "B":  return 3.0;
			case "B-": return 2.7;
			case "C+": return 2.3;
			case "C":  return 2.0;
			case "C-": return 1.7;
			case "D+": return 1.3;
			case "D":  return 1.0;
			case "D-": return 0.7;
			default:   return 0.0;
		}
	}
}