public class Employee extends User {
    private String department;

    public Employee(String id, String username, String password, String name, String department) {
        super(id, username, password, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + getId() + '\'' +
                ", username='" + getUsername() + '\'' +
                ", name='" + getName() + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
