/* AuthUtils.java
this class provides utility methods for handling authentication-related tasks in the pawprint system, such as setting and clearing authentication cookies, and retrieving the authenticated user from an HTTP request.
it is used by the authentication filter and other parts of the system that need to interact with authentication tokens and cookies, providing a centralized place for this logic to ensure consistency across the application. 
*/
package dev.rootkitten;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthUtils {
    private static final String AUTH_COOKIE_NAME = "pawprint-token"; // name of the cookie that will store the authentication token.  

    public static void setAuthCookie(HttpServletResponse response, String token) { // set the authcookie
        Cookie cookie = new Cookie(AUTH_COOKIE_NAME, token); // create a new cookie with the name defined in AUTH_COOKIE_NAME and the value of the authentication token

        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60);

        response.addCookie(cookie);
    }

    public static String getTokenFromRequest(HttpServletRequest request) { // method to retrieve the authentication token from the cookies in an HTTP request. it looks for a cookie with the name defined in AUTH_COOKIE_NAME and returns its value (the token) if found, otherwise returns null.
        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return null;
        }

        for (Cookie cookie : cookies) {
            if (AUTH_COOKIE_NAME.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }

    public static User getUserFromRequest(HttpServletRequest request) { // method to retrieve the authenticated user from an HTTP request. it first gets the authentication token from the request, and if found, verifies the token and returns the corresponding user, otherwise returns null.
        String token = getTokenFromRequest(request);

        if (token == null) {
            return null;
        }

        PawPrint pawPrint = PawPrintProvider.get();

        return pawPrint.verifyToken(token);
    }

    public static void clearAuthCookie(HttpServletResponse response) { // method to clear the authentication cookie from the client's browser. it creates a new cookie with the same name as the authentication cookie, but with an empty value and a max age of 0, which tells the browser to delete the cookie.
        Cookie cookie = new Cookie(AUTH_COOKIE_NAME, "");

        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);

        response.addCookie(cookie);
    }
}