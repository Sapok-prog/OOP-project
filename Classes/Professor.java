import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Professor extends Teacher {
    private int hIndex;
    private List<ResearchPaper> papers;
    private List<ResearchProject> projects;

    public Professor(String id, String username, String password, String name, String department, TeacherTitle title) {
        super(id, username, password, name, department, title);
        this.papers = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.hIndex = 0;
    }

    public void addPaper(ResearchPaper paper) {
        papers.add(paper);
        this.hIndex = calculateHIndex();
    }

    public void addProject(ResearchProject project) {
        projects.add(project);
    }

    public int calculateHIndex() {
        List<Integer> citations = new ArrayList<>();
        for (ResearchPaper paper : papers) {
            citations.add(paper.getCitations());
        }
        citations.sort((a, b) -> b - a);
        int result = 0;
        for (int i = 0; i < citations.size(); i++) {
            if (citations.get(i) >= i + 1) {
                result = i + 1;
            }
        }
        return result;
    }

    public void printPapers(Comparator<ResearchPaper> comparator) {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        sorted.sort(comparator);
        System.out.println("Professor " + getName() + " papers:");
        for (ResearchPaper paper : sorted) {
            System.out.println(paper);
        }
    }

    public int getHIndexValue() {
        return hIndex;
    }

    public void supervise(Student student) {
        System.out.println("Professor " + getName() + " supervises " + student.getName());
    }

    public List<ResearchPaper> getPapers() {
        return papers;
    }

    public void setPapers(List<ResearchPaper> papers) {
        this.papers = papers;
        this.hIndex = calculateHIndex();
    }

    public List<ResearchProject> getProjects() {
        return projects;
    }

    public void setProjects(List<ResearchProject> projects) {
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "name='" + getName() + '\'' +
                ", hIndex=" + hIndex +
                ", title=" + getTitle() +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
