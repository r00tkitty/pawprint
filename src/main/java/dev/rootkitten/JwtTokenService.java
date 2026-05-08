/* JwtTokenService.java
yaahahaahaaa this is the fun part
this class provides JWT token generation and verification functionality for the pawprint system.
it uses the HS256 algorithm to sign tokens and includes user information in the token payload.
 */
package dev.rootkitten;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtTokenService implements TokenService {
    private UserRepository userRepository;
    private PawPrintConfig config;
    private SecretKey secretKey;

    public JwtTokenService(UserRepository userRepository, PawPrintConfig config) { // constructor for JwtTokenService
        this.userRepository = userRepository;
        this.config = config;
        this.secretKey = Keys.hmacShaKeyFor(
                config.getJwtSecret().getBytes(StandardCharsets.UTF_8)
        );
    }

    @Override
    public String createToken(User user) { // create an authentication token for the given user
        Date now = new Date();

        long expirationMillis = config.getJwtExpirationMinutes() * 60L * 1000L;
        Date expirationDate = new Date(now.getTime() + expirationMillis);

        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId", user.getId())
                .claim("role", user.getRole().name())
                .issuedAt(now)
                .expiration(expirationDate)
                .signWith(secretKey)
                .compact();
    }

    @Override
    public User verifyToken(String token) { // verify the token and return the user
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            String username = claims.getSubject();

            return userRepository.findByUsername(username);
        } catch (Exception e) {
            return null;
        }
    }
}