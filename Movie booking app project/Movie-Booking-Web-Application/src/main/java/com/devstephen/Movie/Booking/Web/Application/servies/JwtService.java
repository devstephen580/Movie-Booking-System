package com.devstephen.Movie.Booking.Web.Application.servies;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

  @Value("${jwt.secret}")
  private String secretKey;

  @Value("${jwt.expiration}")
  private Long jwtExpiration;

  public String extractUsername(String jwtToken){

    return extractClaims(jwtToken, Claims::getSubject);
  }

  public <T> T extractClaims (String jwtToken, Function<Claims, T> claimsResolver){
    final Claims claims = extractAllClaims(jwtToken);
    return claimsResolver.apply(claims);
  }

  private Claims extractAllClaims (String jwtToken){
    return Jwts
        .parser()
        .verifyWith(getSignInkey())
        .build()
        .parseSignedClaims(jwtToken)
        .getPayload();
  }

  private SecretKey getSignInkey() {
    return Keys.hmacShaKeyFor(secretKey.getBytes());
  }

  public String generateToken(UserDetails userDetails){
    return generateToken(new HashMap<>(), userDetails);
  }

  public String generateToken(Map<String, Object> extractClaims, UserDetails userDetails){
    return Jwts.builder()
        .claims(extractClaims)
        .subject(userDetails.getUsername())
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
        .signWith(getSignInkey())
        .compact();
  }

  public boolean isTokenValid(String jwtToken, UserDetails userDetails){
    final String username = extractUsername(jwtToken);

    return (userDetails.getUsername().equals(username) && !isTokenExpeired(jwtToken));
  }

  private boolean isTokenExpeired(String jwtToken){
    return extractExpiration(jwtToken).before(new Date());
  }

  private Date extractExpiration (String jwtToken){
    return extractClaims(jwtToken, Claims::getExpiration);
  }
}
