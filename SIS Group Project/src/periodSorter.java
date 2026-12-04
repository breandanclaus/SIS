import java.util.Comparator;

public class periodSorter implements Comparator<Student>
{
    private int period;

    public periodSorter(int period)
    {
        this.period = period;
    }
    public int compare(Student s1, Student s2)
    {
        String class1 = getClassForPeriod(s1);
        String class2 = getClassForPeriod(s2);

        int classCompare = class1.compareToIgnoreCase(class2);
        
        // If they have the same class in that period, sort alphabetically by last name
        if (classCompare == 0)
        {
            return s1.getLastName().compareToIgnoreCase(s2.getLastName());
        }
        return classCompare;
    }

    private String getClassForPeriod(Student s)
    {
        switch (period)
        {
            case 1:  return s.getClassOne();
            case 2:  return s.getClassTwo();
            case 3:  return s.getClassThree();
            default: return "";
        }
    }
}