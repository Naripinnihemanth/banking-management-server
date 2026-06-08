package com.backend.server.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    private String key="CVWKsLCeVa+mH+yCCOgFQ+gGXIdG5DSly/WJGEmpstY=";

//    public JwtService() throws NoSuchAlgorithmException {
//        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
//        SecretKey secretKey = keyGenerator.generateKey();
//        key = Base64.getEncoder().encodeToString(secretKey.getEncoded());
//    }

    public String generateKey(String username){
        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .and()
                .signWith(genKey())
                .compact();
    }

    private SecretKey genKey() {
        byte[] keybytes = Decoders.BASE64.decode(key);
        return Keys.hmacShaKeyFor(keybytes);
    }

    public String extractUsername(String authToken) {
        return extractClaims(authToken, Claims::getSubject);
    }

    private <T> T extractClaims(String authToken,  Function<Claims,T> getSubject) {
        Claims claims = extractAllClaims(authToken);
        return getSubject.apply(claims);
    }

    private Claims extractAllClaims(String authToken) {
        return Jwts.parser()
                .verifyWith(genKey())
                .build()
                .parseSignedClaims(authToken)
                .getPayload();
    }

    public boolean validate(String authToken, UserDetails userDetails) {

        final String username = extractUsername(authToken);
        return username.equals(userDetails.getUsername()) && !isExpaired(authToken);

    }

    private boolean isExpaired(String authToken) {
        return extractClaims(authToken,Claims::getExpiration).before(new Date());
    }
}
