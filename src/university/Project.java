import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    public String name;
    public Date start;
    public Date end;
    public List<Participation> participations = new ArrayList<Participation>();

    public Project(String name, Date start, Date end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }
}