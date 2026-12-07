import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    public String fieldOfStudy;
    public List<Institute> institutes = new ArrayList<Institute>();
    public List<Participation> participations = new ArrayList<Participation>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public void attachToInstitute(Institute institute) {
        institutes.add(institute);
        institute.associates.add(this);
    }

    public void joinProject(Project project, int hours) {
        Participation p = new Participation(this, project, hours);
        participations.add(p);
        project.participations.add(p);
    }
}