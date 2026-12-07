public class Participation {
    public ResearchAssociate associate;
    public Project project;
    public int hours;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }
}