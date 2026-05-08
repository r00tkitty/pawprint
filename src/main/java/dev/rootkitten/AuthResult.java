/* AuthResult.java
this class represents the result of an authentication operation, such as registration or login.
it contains information about whether the operation was successful, any messages to return to the user, the authenticated user (if successful), and an authentication token (if applicable).

this class is used by AuthService, and returned to the caller (like PawPrint) to provide a consistent way to handle authentication results across the system.
 */
package dev.rootkitten;

public class AuthResult {
    private boolean success; // indicates whether the authentication operation was successful
    private String message; // a message to provide feedback to the user (e.g., error messages or success messages)
    private User user; // the authenticated user object (if authentication was successful)
    private String token; // an authentication token (e.g., JWT) that can be used for subsequent authenticated requests (if applicable)

    private AuthResult(boolean success, String message, User user, String token) { // private constructor to enforce the use of static factory methods
        this.success = success; 
        this.message = message;
        this.user = user;
        this.token = token;
    }

    public static AuthResult success(String message, User user) { // method to create a successful authentication result without a token. this is used for registration, where we don't need to return a token immediately.
        return new AuthResult(true, message, user, null);
    }

    public static AuthResult success(String message, User user, String token) { // method to create a successful authentication result with a token
        return new AuthResult(true, message, user, token);
    }

    public static AuthResult failure(String message) {

        return new AuthResult(false, message, null, null);
    }

    public boolean isSuccess() { // check if success
        return success;
    }

    public String getMessage() { // get the message
        return message;
    }

    public User getUser() { // get the user
        return user;
    }

    public String getToken() { // get the token
        return token;
    }
}