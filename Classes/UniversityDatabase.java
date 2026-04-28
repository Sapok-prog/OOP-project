import java.util.ArrayList;
import java.util.List;

public class UniversityDatabase {
    private static UniversityDatabase instance;
    private List<User> users;
    private List<Course> courses;

    private UniversityDatabase() {
        users = new ArrayList<>();
        courses = new ArrayList<>();
    }

    public static UniversityDatabase getInstance() {
        if (instance == null) {
            instance = new UniversityDatabase();
        }
        return instance;
    }

    public void saveData() {
        System.out.println("Data saved");
    }

    public void loadData() {
        System.out.println("Data loaded");
    }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}