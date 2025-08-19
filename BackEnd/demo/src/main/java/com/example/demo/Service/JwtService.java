package com.example.demo.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    //Secret Key
    @Value("${security.jwt.secret-key}")
    private String secretKey;

    //Expiration token
    @Value("${security.jwt.expiration-time}")
    private long tokenExpiration;

    /**
     * Secret Key turns into bytes and used in 
     * to check if its a correct token in this website
    **/
    public Key getSignInKey(){
        byte[] keyByte = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyByte);
    }

    /**
     * Generate the token using the UserDetails first
    **/
    public String generateToken(UserDetails userDetails){
        return generateToken(new HashMap<>(), userDetails);
    }

    /**
     * Generate the token via midman
    **/
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails){
        return buildToken(extraClaims, userDetails, tokenExpiration);
    }

    /**
     * The first process where the token is being created
    **/
    public String buildToken(Map<String, Object> extraClaims, UserDetails userDetails, long tokenExpiration){
        return Jwts
                    .builder()
                    .setClaims(extraClaims)
                    .setSubject(userDetails.getUsername())
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + tokenExpiration))
                    .signWith(getSignInKey())
                    .compact();
    }

    /**
     * This is where you extract the token and request what you want to get with that token
     * it can be the users username or te expiration of the token
    **/
    public <T> T extractClaims(String token, Function<Claims, T> claimResolver) {
        final Claims claim = extractAllClaims(token);
        return claimResolver.apply(claim);
    }

    /**
     * Extract the token and get all its value, like its body 
    **/
    public Claims extractAllClaims(String token){
        return Jwts
                    .parserBuilder()
                    .setSigningKey(getSignInKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
    }

    /**
     * We extract the token and demanding to get the username to check for later
    **/
    public String extractUsername(String token){
        return extractClaims(token, Claims::getSubject);
    }

    /**
     * We use the extract claims to get the expiration date
    **/
    public Date extractExpiration(String token){
        return extractClaims(token, Claims::getExpiration);
    }

    /**
     * Check if token is expired
    **/
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}
