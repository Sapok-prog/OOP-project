public class Admin extends User {
    public Admin(String id, String username, String password, String name) {
        super(id, username, password, name);
    }

    public void addUser(User user) {
        System.out.println("Admin " + getName() + " added user " + user.getUsername());
    }

    public void removeUser(String id) {
        System.out.println("Admin " + getName() + " removed user with id " + id);
    }

    public void updateUser(User user) {
        System.out.println("Admin " + getName() + " updated user " + user.getUsername());
    }

    public void viewLogs() {
        System.out.println("Admin " + getName() + " viewed system logs.");
    }

    @Override
    public String toString() {
        return "Admin{" +
                "name='" + getName() + '\'' +
                ", username='" + getUsername() + '\'' +
                '}';
    }
}
