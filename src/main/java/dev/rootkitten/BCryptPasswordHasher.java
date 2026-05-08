/* BCryptPasswordHasher.java
this is the bcrypt hasher 
 */
package dev.rootkitten;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class BCryptPasswordHasher implements PasswordHasher {
    @Override
    public String hash(String password) { // hash the given password
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    @Override
    public boolean verify(String password, String passwordHash) { // verify that the password matches the hash
        BCrypt.Result result = BCrypt.verifyer().verify(
                password.toCharArray(),
                passwordHash.toCharArray()
        );

        return result.verified;
    }
}