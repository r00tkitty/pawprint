/* loginservlet.java
this servlet handles the login process for the pawprint system. it receives login requests, extracts the username and password from the request parameters, and uses the AuthService to authenticate the user. if authentication is successful, it sets an authentication cookie and redirects the user to their dashboard. if authentication fails, it redirects back to the login page with an error message.
 */
package dev.rootkitten;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/pawprint/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) // method to handle POST requests for user login, dealing with username and password extraction, authentication, and redirection
            throws ServletException, IOException {
        String username = request.getParameter("username"); // extract the username from the request parameters
        String password = request.getParameter("password"); // extract the password from the request parameters

        PawPrint pawPrint = PawPrintProvider.get(); // get the PawPrint instance to perform authentication

        AuthResult result = pawPrint.login(username, password); // attempt to log in the user using the provided credentials

        if (result.isSuccess()) { // if the authentication is successful, set the auth cookie and redirect to the dashboard
            AuthUtils.setAuthCookie(response, result.getToken());
            response.sendRedirect(request.getContextPath() + "/pawprint/dashboard");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/login.html?error=invalid"); // if the authentication fails, redirect back to the login page with an error parameter
    }
}