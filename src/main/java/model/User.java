package model;

public class User {

    private static Long nextId = 1L;

    private Long id;
    private String username;
    private String email;

    public User(String username, String email) {
        this.id = nextId++;
        this.username = username;
        this.email = email;
    }

    public Long getId() {
        return this.id;
    }

    public String getUsername() {
        return this.username;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "model.User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

//    @Override
//    public model.User equals() {
//
//    }
}