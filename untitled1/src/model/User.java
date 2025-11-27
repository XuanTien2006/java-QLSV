package model;

public class User {
    private String username;
    private String password;
    private String fullName;

    public User(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    // getter setter
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
}