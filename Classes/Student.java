import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private int year;
    private double gpa;
    private int credits;
    private int failCount;
    private List<Course> courses;
    private Researcher supervisor;

    public Student(String id, String username, String password, String name, int year) {
        super(id, username, password, name);
        this.year = year;
        this.gpa = 0.0;
        this.credits = 0;
        this.failCount = 0;
        this.courses = new ArrayList<>();
    }

    public void registerForCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.enroll(this);
            System.out.println(getName() + " registered for course " + course.getName());
        }
    }

    public void viewMarks() {
        System.out.println(getName() + " is viewing marks.");
    }

    public void viewTranscript() {
        System.out.println(getName() + " is viewing transcript.");
    }

    public void rateTeacher(Teacher teacher, double score) {
        System.out.println(getName() + " rated teacher " + teacher.getName() + " with score " + score);
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getFailCount() {
        return failCount;
    }

    public void setFailCount(int failCount) {
        this.failCount = failCount;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public Researcher getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(Researcher supervisor) {
        this.supervisor = supervisor;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", year=" + year +
                ", gpa=" + gpa +
                ", credits=" + credits +
                ", failCount=" + failCount +
                '}';
    }
}
