/* Main.java
 */
package dev.rootkitten;

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) { // main entry point of the application
        PawPrintConfig config;
        try {
            File configFile = new File("config.properties");
            if (configFile.exists()) {
                config = PawPrintConfig.loadFromProperties(configFile.getPath());
            } else {
                config = new PawPrintConfig(); // fallback to default
                System.out.println("No config.properties found, falling back to default config.");
            }
        } catch (IOException e) {
            System.err.println("Failed to load config.properties: " + e.getMessage());
            return;
        }

        PawPrint pawPrint = new PawPrint(config);

        AuthResult registerResult = pawPrint.register(
                "vinny",
                "vinny@example.com",
                "password123"
        );

        System.out.println("Register result: " + registerResult.getMessage());

        AuthResult loginResult = pawPrint.login(
                "vinny",
                "password123"
        );

        System.out.println("Login result: " + loginResult.getMessage());
        System.out.println("Token: " + loginResult.getToken());

        User tokenUser = pawPrint.verifyToken(loginResult.getToken());

        if (tokenUser != null) {
            System.out.println("Token belongs to: " + tokenUser.getUsername());
        }

        if (pawPrint.isLoggedIn()) {
            User currentUser = pawPrint.getCurrentUser();

            System.out.println("Logged in as:");
            System.out.println("ID: " + currentUser.getId());
            System.out.println("Username: " + currentUser.getUsername());
            System.out.println("Email: " + currentUser.getEmail());
            System.out.println("Role: " + currentUser.getRole());
        }
    }
}