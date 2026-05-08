/* UserRepository.java
this interface defines the contract for managing user data in the pawprint system. it provides methods for checking if a username exists, saving a new user, and finding a user by their username.
 */
package dev.rootkitten;

public interface UserRepository {
    boolean usernameExists(String username); // method to check if a given username is already taken in the database

    void save(User user); // method to persist a new user record into the database

    User findByUsername(String username); // method to retrieve a user record by their username
}