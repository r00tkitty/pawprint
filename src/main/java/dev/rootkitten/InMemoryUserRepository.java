/* InMemoryUserRepository.java
this class provides an in-memory implementation of the UserRepository interface for storing and retrieving user information.
in simple terms, it uses a HashMap to store users by their username, and it assigns incremental IDs to new users when they are saved.
this implementation is useful for testing and development purposes, as it allows us to quickly set up a user repository without needing to connect to a real database. however, it is not suitable for production use due to its lack of persistence and scalability. i merely implemented this to have a working user repository for testing the authentication logic before implementing the database-backed version.
 */
package dev.rootkitten;

import java.util.HashMap;
import java.util.Map;

public class InMemoryUserRepository implements UserRepository {
    private Map<String, User> usersByUsername = new HashMap<>();
    private int nextId = 1;

    @Override
    public boolean usernameExists(String username) { // check if the given username exists
        return usersByUsername.containsKey(username);
    }

    @Override
    public void save(User user) { // save the user to the repository
        User userWithId = new User(
                nextId,
                user.getUsername(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole()
        );

        usersByUsername.put(userWithId.getUsername(), userWithId);
        nextId++;
    }

    @Override
    public User findByUsername(String username) { // find a user by their username
        return usersByUsername.get(username);
    }
}