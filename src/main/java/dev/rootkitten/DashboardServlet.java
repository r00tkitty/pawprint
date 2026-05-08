/* DashboardServlet.java
this servlet handles the display of the user's dashboard after successful authentication.
it retrieves the authenticated user from the request and displays their information.
this dashboard is not implemented in the UI yet, but this servlet serves as a placeholder for where that logic will go in the future. it also includes a logout form that will allow users to log out of their session.
 */
package dev.rootkitten;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/pawprint/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = AuthUtils.getUserFromRequest(request);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // all this will get a proper UI later. for now, just display the user's info and a logout button.
        out.println("""
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Paw Print Dashboard</title>
                </head>
                <body>
                """);

        out.println("<h1>Welcome, " + escapeHtml(user.getUsername()) + "</h1>");
        out.println("<p>Email: " + escapeHtml(user.getEmail()) + "</p>");
        out.println("<p>Role: " + user.getRole() + "</p>");

        out.println("""
                    <form method="post" action="logout">
                        <button type="submit">Logout</button>
                    </form>
                </body>
                </html>
                """);
    }

    private String escapeHtml(String value) { // escape HTML characters in the given string
        if (value == null) {
            return "";
        }

        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}