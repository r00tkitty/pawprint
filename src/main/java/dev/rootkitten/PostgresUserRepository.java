/* PostgresUserRepository.java
this class implements the UserRepository interface using a PostgreSQL database. it provides methods for checking if a username exists, saving a new user, and finding a user by their username. it uses JDBC to connect to the database and execute SQL queries. the database connection details are provided through the PawPrintConfig object passed to the constructor. this implementation allows the PawPrint system to persist user data in a PostgreSQL database, making it suitable for production use. 
*/
package dev.rootkitten;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PostgresUserRepository implements UserRepository {
    private PawPrintConfig config;

    public PostgresUserRepository(PawPrintConfig config) { // constructor for PostgresUserRepository
        this.config = config;
    }

    private Connection getConnection() throws SQLException { // get the connection
        return DriverManager.getConnection(
                config.getDatabaseUrl(),
                config.getDatabaseUsername(),
                config.getDatabasePassword()
        );
    }

    @Override
    public boolean usernameExists(String username) { // check if the given username exists
        String sql = "SELECT COUNT(*) FROM accounts WHERE username = ?";

        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, username);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                return count > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public void save(User user) { // save the user to the repository
        String sql = """
                INSERT INTO accounts (username, email, password_hash, role)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPasswordHash());
            statement.setString(4, user.getRole().name());

            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User findByUsername(String username) { // find a user by their username
        String sql = """
                SELECT id, username, email, password_hash, role
                FROM accounts
                WHERE username = ?
                """;

        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, username);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int id = resultSet.getInt("id");
                String foundUsername = resultSet.getString("username");
                String email = resultSet.getString("email");
                String passwordHash = resultSet.getString("password_hash");
                Role role = Role.valueOf(resultSet.getString("role"));

                return new User(id, foundUsername, email, passwordHash, role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}