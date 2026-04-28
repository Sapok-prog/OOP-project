import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Researcher {
    private User user;
    private int hIndex;
    private List<ResearchPaper> papers;

    public Researcher(User user) {
        this.user = user;
        this.papers = new ArrayList<>();
        this.hIndex = 0;
    }

    public void addPaper(ResearchPaper paper) {
        papers.add(paper);
        this.hIndex = calculateHIndex();
    }

    public int getHIndex() {
        return hIndex;
    }

    public int calculateHIndex() {
        List<Integer> citations = new ArrayList<>();
        for (ResearchPaper paper : papers) {
            citations.add(paper.getCitations());
        }
        Collections.sort(citations, Collections.reverseOrder());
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
        System.out.println("Research papers for " + user.getName() + ":");
        for (ResearchPaper paper : sorted) {
            System.out.println(paper);
        }
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<ResearchPaper> getPapers() {
        return papers;
    }

    public void setPapers(List<ResearchPaper> papers) {
        this.papers = papers;
        this.hIndex = calculateHIndex();
    }

    @Override
    public String toString() {
        return "Researcher{" +
                "user=" + user +
                ", hIndex=" + hIndex +
                ", papers=" + papers.size() +
                '}';
    }
}
