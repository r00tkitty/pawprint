/* DatabaseInitializer.java
this class is responsible for initializing the database schema for the pawprint system.
it creates the necessary tables and ensures the database is in a consistent state.
this database consists of a single "accounts" table that stores user information, including username, email, password hash, and role.
this class is typically run at application startup to ensure the database is ready for use by the rest of the system.
 */
package dev.rootkitten;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    private PawPrintConfig config;

    public DatabaseInitializer(PawPrintConfig config) { // constructor for DatabaseInitializer
        this.config = config;
    }

    public void initialize() { // initialize the database
        String sql = """
                CREATE TABLE IF NOT EXISTS accounts (
                    id SERIAL PRIMARY KEY,
                    username VARCHAR(50) NOT NULL UNIQUE,
                    email VARCHAR(255) NOT NULL UNIQUE,
                    password_hash TEXT NOT NULL,
                    role VARCHAR(20) NOT NULL DEFAULT 'USER'
                );
                """;

        try (
                Connection connection = DriverManager.getConnection(
                        config.getDatabaseUrl(),
                        config.getDatabaseUsername(),
                        config.getDatabasePassword()
                );

                Statement statement = connection.createStatement()
        ) {
            statement.execute(sql);
            System.out.println("Database initialized.");
        } catch (SQLException e) {
            System.out.println("Database initialization failed.");
            e.printStackTrace();
        }
    }
}