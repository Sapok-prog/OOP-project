import java.util.ArrayList;
import java.util.List;

public class Course {
    private String id;
    private String name;
    private int credits;
    private List<Teacher> instructors;
    private List<Student> students;

    public Course(String id, String name, int credits) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addInstructor(Teacher t) {
        if (!instructors.contains(t)) {
            instructors.add(t);
            t.getCourses().add(this);
        }
    }

    public void enroll(Student s) {
        if (!students.contains(s)) {
            students.add(s);
            if (!s.getCourses().contains(this)) {
                s.getCourses().add(this);
            }
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public List<Teacher> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Teacher> instructors) {
        this.instructors = instructors;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", credits=" + credits +
                ", instructors=" + instructors.size() +
                ", students=" + students.size() +
                '}';
    }
}
