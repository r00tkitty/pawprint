/* RegisterServlet.java
this servlet handles the registration of new users. it processes POST requests to the /pawprint/register endpoint, extracts the username, email, and password from the request parameters, and attempts to register the user using the PawPrint instance. if the registration is successful, it redirects the user to the login page with a success message. if the registration fails, it redirects the user back to the registration page with an error message.
*/
package dev.rootkitten;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/pawprint/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) // method to handle POST requests for user registration, extracting details, saving the user, and redirecting appropriately
            throws ServletException, IOException {
        String username = request.getParameter("username"); // extract the username from the request parameters
        String email = request.getParameter("email"); // extract the email from the request parameters
        String password = request.getParameter("password"); // extract the password from the request parameters

        PawPrint pawPrint = PawPrintProvider.get(); // get the PawPrint instance to handle the registration logic

        AuthResult result = pawPrint.register(username, email, password); // attempt to register a new user using the extracted details

        if (result.isSuccess()) { // if the registration is successful, redirect to the login page with a success parameter
            response.sendRedirect(request.getContextPath() + "/login.html?registered=true");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/register.html?error=failed"); // if the registration fails, redirect back to the registration page showing an error
    }
}