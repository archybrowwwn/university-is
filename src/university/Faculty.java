import java.util.ArrayList;
import java.util.List;

public class Faculty {
    public String name;
    public Employee dean;
    public List<Institute> institutes = new ArrayList<Institute>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }
}