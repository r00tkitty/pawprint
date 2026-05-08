/* User.java
this class represents a user in the pawprint system. it contains fields for the user's id, username, email, password hash, and role. this class is used throughout the system to represent authenticated users and manage their information. it is returned as part of the AuthResult when a user successfully registers or logs in, and is also used by the SessionManager to keep track of the currently logged-in user.
 */
package dev.rootkitten;

public class User {
    private int id;
    private String username;
    private String email;
    private String passwordHash;
    private Role role;

    public User(int id, String username, String email, String passwordHash, Role role) { // constructor for User
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public int getId() { // get the id
        return id;
    }

    public String getUsername() { // get the username
        return username;
    }

    public String getEmail() { // get the email
        return email;
    }

    public String getPasswordHash() { // get the passwordhash
        return passwordHash;
    }

    public Role getRole() { // get the role
        return role;
    }
}