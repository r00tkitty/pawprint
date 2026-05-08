/* Role.java
this enum represents the roles that a user can have in the pawprint system. currently, there are two roles: USER and ADMIN. this allows for easy management of user permissions and access control throughout the application.
*/
package dev.rootkitten;

public enum Role {
    USER, // represents a standard user with basic permissions
    ADMIN // represents an administrator with elevated privileges
}
