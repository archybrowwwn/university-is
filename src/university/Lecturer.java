import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    public List<Course> courses = new ArrayList<Course>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teach(Course course) {
        courses.add(course);
        course.lecturers.add(this);
    }
}