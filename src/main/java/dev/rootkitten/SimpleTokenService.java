/* SimpleTokenService.java
This class provides a simple implementation of the TokenService interface. 
Much like SimplePasswordHasher, this was used before I implemented JwtTokenService, and it can still be used for testing or as a fallback token service if needed.
 */
package dev.rootkitten;

public class SimpleTokenService implements TokenService {
    private UserRepository userRepository;

    public SimpleTokenService(UserRepository userRepository) { // constructor for SimpleTokenService
        this.userRepository = userRepository;
    }

    @Override
    public String createToken(User user) { // create an authentication token for the given user
        return "fake_token_for_" + user.getUsername();
    }

    @Override
    public User verifyToken(String token) { // verify the token and return the user
        if (token == null || !token.startsWith("fake_token_for_")) {
            return null;
        }

        String username = token.replace("fake_token_for_", "");

        return userRepository.findByUsername(username);
    }
}