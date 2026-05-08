/* TokenService.java
This interface defines the contract for token services in the PawPrint system.
it has methods for creating tokens for authenticated users, and verifying tokens to retrieve the associated user.
this allows for different token implementations (like JWTs, simple tokens, etc.) to be used interchangeably within the system, as long as they adhere to this interface.
 */
package dev.rootkitten;

public interface TokenService {
    String createToken(User user); // method to generate a new authentication token for the given authenticated user

    User verifyToken(String token); // method to parse and verify an authentication token and return the associated user if valid
}