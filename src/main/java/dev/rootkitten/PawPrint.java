/*
PawPrint.java
this is where the magic happens. this is the main entry point for the system.
other projects should talk to this class instead of directly using AuthService, repositories, hashers, or token services.

it exposes simple methods like register, login, logout, and verifyToken.
this keeps PawPrint easier to plug into future Java web apps.
*/
package dev.rootkitten;

public class PawPrint {
    private AuthService authService; // this is the main service that handles all authentication logic

    public PawPrint(PawPrintConfig config) { // constructor for PawPrint
        DatabaseInitializer initializer = new DatabaseInitializer(config);
        initializer.initialize();

        UserRepository userRepository = new PostgresUserRepository(config);
        PasswordHasher passwordHasher = new BCryptPasswordHasher();
        SessionManager sessionManager = new SessionManager();
        TokenService tokenService = new JwtTokenService(userRepository, config);

        authService = new AuthService(userRepository, passwordHasher, sessionManager, tokenService);
    }
    public PawPrint() { // constructor for PawPrint
        this(new PawPrintConfig());
    }
    public void start() { // start the application or server
        System.out.println("Welcome to Paw Print!");
    }

    public AuthResult register(String username, String email, String password) { // handle user registration
        return authService.register(username, email, password);
    }

    public AuthResult login(String username, String password) { // handle user login
        return authService.login(username, password);
    }

    public void logout() { // handle user logout
        authService.logout();
    }

    public boolean isLoggedIn() { // check if loggedin
        return authService.isLoggedIn();
    }

    public User getCurrentUser() { // get the currentuser
        return authService.getCurrentUser();
    }
    public User verifyToken(String token) { // verify the token and return the user
        return authService.verifyToken(token);
    }
}