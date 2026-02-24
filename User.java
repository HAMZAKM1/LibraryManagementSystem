public class User {
    private String name;
    private int userId;

    // Constructor
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Getters
    public int getUserId() { return userId; }
    public String getName() { return name; }

    // Display User Info
    public void displayUser() {
        System.out.println("ID: " + userId + " | Name: " + name);
    }
}