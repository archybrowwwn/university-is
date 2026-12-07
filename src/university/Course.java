import java.util.ArrayList;
import java.util.List;

public class Course {
    public String name;
    public int id;
    public float hours;
    public List<Lecturer> lecturers = new ArrayList<Lecturer>();

    public Course(String name, int id, float hours) {
        this.name = name;
        this.id = id;
        this.hours = hours;
    }
}