import java.util.ArrayList;
import java.util.List;

public class University {
    public String name;
    public List<Faculty> faculties = new ArrayList<Faculty>();

    public University(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }
}