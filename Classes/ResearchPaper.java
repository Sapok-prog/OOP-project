import java.util.Date;
import java.util.List;

public class ResearchPaper implements Comparable<ResearchPaper> {
    private String title;
    private List<String> authors;
    private String journal;
    private String doi;
    private Date datePublished;
    private int citations;
    private int pages;

    public ResearchPaper(String title, List<String> authors, String journal, 
                         String doi, Date datePublished, int citations, int pages) {
        this.title = title;
        this.authors = authors;
        this.journal = journal;
        this.doi = doi;
        this.datePublished = datePublished;
        this.citations = citations;
        this.pages = pages;
    }

    @Override
    public int compareTo(ResearchPaper other) {
        return Integer.compare(this.citations, other.citations);
    }

    @Override
    public String toString() {
        return "ResearchPaper{" +
                "title='" + title + '\'' +
                ", authors=" + authors +
                ", journal='" + journal + '\'' +
                ", doi='" + doi + '\'' +
                ", datePublished=" + datePublished +
                ", citations=" + citations +
                ", pages=" + pages +
                '}';
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<String> getAuthors() { return authors; }
    public void setAuthors(List<String> authors) { this.authors = authors; }
    public String getJournal() { return journal; }
    public void setJournal(String journal) { this.journal = journal; }
    public String getDoi() { return doi; }
    public void setDoi(String doi) { this.doi = doi; }
    public Date getDatePublished() { return datePublished; }
    public void setDatePublished(Date datePublished) { this.datePublished = datePublished; }
    public int getCitations() { return citations; }
    public void setCitations(int citations) { this.citations = citations; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
}