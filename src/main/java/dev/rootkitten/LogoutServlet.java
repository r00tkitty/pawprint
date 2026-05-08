/* LogoutServlet.java
this servlet handles the logout process. it receives logout requests, clears the authentication cookie, and redirects the user back to the login page. this allows users to securely end their session and ensures that their authentication token is no longer valid for future requests.
 */
package dev.rootkitten;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/pawprint/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) // method to handle POST requests for user logout, clearing the auth cookie and redirecting to the login page
            throws ServletException, IOException {
        AuthUtils.clearAuthCookie(response); // clear the authentication cookie from the client's browser
        response.sendRedirect(request.getContextPath() + "/login.html"); // redirect the user back to the login page
    }
}