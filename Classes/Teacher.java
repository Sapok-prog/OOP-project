import java.util.ArrayList;
import java.util.List;

public class Teacher extends Employee {
    private TeacherTitle title;
    private List<Course> courses;

    public Teacher(String id, String username, String password, String name, String department, TeacherTitle title) {
        super(id, username, password, name, department);
        this.title = title;
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public TeacherTitle getTitle() {
        return title;
    }

    public void setTitle(TeacherTitle title) {
        this.title = title;
    }

    public void viewCourses() {
        System.out.println("Teacher " + getName() + " is teaching: " + courses);
    }

    public void putMark(Student student, Course course, Mark mark) {
        System.out.println("Assigning mark " + mark + " to " + student.getName() + " for course " + course.getName());
    }

    public void viewStudents() {
        System.out.println("Teacher " + getName() + " can view students from courses: " + courses);
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + getName() + '\'' +
                ", title=" + title +
                ", department='" + getDepartment() + '\'' +
                ", courses=" + courses +
                '}';
    }
}
