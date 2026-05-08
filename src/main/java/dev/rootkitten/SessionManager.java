/* SessionManager.java
this class manages user sessions, allowing users to log in and out of the application. it keeps track of the currently logged-in user and provides methods for checking the login status and accessing the current user.
 */
package dev.rootkitten;

public class SessionManager {
    private User currentUser; // variable to hold the currently logged-in user

    public void login(User user) { // method to log in a user, takes a User object as a parameter
        currentUser = user;
    }

    public void logout() { // method to log out the current user, sets the currentUser variable to null
        currentUser = null;
    }

    public User getCurrentUser() { // method to get the currently logged-in user, returns the currentUser variable
        return currentUser;
    }

    public boolean isLoggedIn() { // method to check if a user is currently logged in, returns true if currentUser is not null, otherwise returns false
        return currentUser != null;
    }
}