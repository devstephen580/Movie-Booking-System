package com.devstephen.Movie.Booking.Web.Application.jwt;

import com.devstephen.Movie.Booking.Web.Application.repos.UserRepo;
import com.devstephen.Movie.Booking.Web.Application.servies.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

  private UserRepo userRepo;
  private JwtService jwtService;

  public JwtAuthFilter(UserRepo userRepo, JwtService jwtService) {
    this.userRepo = userRepo;
    this.jwtService = jwtService;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {

    final String authHeader = request.getHeader("Authorization");
    final String jwtToken;
    final String username;

    if (authHeader == null || !authHeader.startsWith("Bearer")){
      filterChain.doFilter(request, response);
      return;
    }

    //Extract jwtToken from the header
    jwtToken = authHeader.substring(7);
    username = jwtService.extractUsername(jwtToken);


   //Check if we have a username and no authentication
   if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){
     var userdetails = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found."));

     //Validate the token
     if (jwtService.isTokenValid(jwtToken, userdetails)){

       //create authentication with user roles
       List<SimpleGrantedAuthority> authorities = userdetails.getRoles().stream()
           .map(SimpleGrantedAuthority::new)
           .toList();

       UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userdetails, null, authorities);


       //Set authentication details
       authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

       //Updatethe security context with authentication
       SecurityContextHolder.getContext().setAuthentication(authToken);

     }
   }
   filterChain.doFilter(request, response);
  }
}
