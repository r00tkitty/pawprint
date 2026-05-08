/* SimplePasswordHasher.java
This class provides a simple implementation of the PasswordHasher interface. 
this was used before i implemented BCryptPasswordHasher, and it can still be used for testing or as a fallback hasher if needed.
 */
package dev.rootkitten;

public class SimplePasswordHasher implements PasswordHasher {
    @Override
    public String hash(String password) { // hash the given password
        return "fake_hash_" + password;
    }

    @Override
    public boolean verify(String password, String passwordHash) { // verify that the password matches the hash
        return passwordHash.equals(hash(password));
    }
}