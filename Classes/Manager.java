public class Manager extends Employee {
    public Manager(String id, String username, String password, String name, String department) {
        super(id, username, password, name, department);
    }

    public void approveRegistration(Student student, Course course) {
        System.out.println("Manager " + getName() + " approved registration of " + student.getName() + " for course " + course.getName());
    }

    public void assignCourseToTeacher(Course course, Teacher teacher) {
        course.addInstructor(teacher);
        System.out.println("Manager " + getName() + " assigned course " + course.getName() + " to teacher " + teacher.getName());
    }

    public void createReport() {
        System.out.println("Manager " + getName() + " created a report.");
    }

    public void viewStudentsByGpa() {
        System.out.println("Manager " + getName() + " is viewing students by GPA.");
    }

    @Override
    public String toString() {
        return "Manager{" +
                "name='" + getName() + '\'' +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
