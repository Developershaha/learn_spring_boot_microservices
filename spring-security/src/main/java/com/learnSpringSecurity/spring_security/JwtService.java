
package com.learnSpringSecurity.spring_security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;

@Service
public class JwtService {

    private static final String SECRET =
            "sahahjidfsafdsafsdaffgasseeeedfgdfgdfgdfgdfgdfg=";

    // 1. Generate JWT token
    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .addClaims(new HashMap<>())
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 2. Generate secret key
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }
    // 3. Verify signature and extract claims
    public Claims varifySignatureAndExtractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }



    // 4. Extract username
    public String extractUsername(String token) {

        return varifySignatureAndExtractClaims(token).getSubject();
    }

    // get expiration

    public Date getExpiration(String token){
        return varifySignatureAndExtractClaims(token).getExpiration();
    }
    // is token expired
    public boolean isTokenExpired(String token){
        return getExpiration(token).before(new Date());
    }
}
