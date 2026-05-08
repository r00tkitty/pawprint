/* PasswordHasher.java
this interface defines the contract for password hashing and verification in the pawprint system. it has two methods: hash, which takes a plaintext password and returns a hashed version of it, and verify, which takes a plaintext password and a hashed password and returns a boolean indicating whether the plaintext password matches the hashed password. this allows for different hashing implementations (like bcrypt, scrypt, etc.) to be used interchangeably within the system, as long as they adhere to this interface.
 */
package dev.rootkitten;

public interface PasswordHasher {
    String hash(String password); // method to take a plaintext password and return a hashed version of it for secure storage

    boolean verify(String password, String passwordHash); // method to take a plaintext password and a hashed password and determine if they match
}