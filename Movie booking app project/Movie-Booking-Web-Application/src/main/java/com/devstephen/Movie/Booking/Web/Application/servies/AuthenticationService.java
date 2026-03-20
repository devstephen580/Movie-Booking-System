package com.devstephen.Movie.Booking.Web.Application.servies;

import com.devstephen.Movie.Booking.Web.Application.dto.LoginRequestDto;
import com.devstephen.Movie.Booking.Web.Application.dto.LoginResponseDto;
import com.devstephen.Movie.Booking.Web.Application.dto.RegisterRequestDto;
import com.devstephen.Movie.Booking.Web.Application.entities.User;
import com.devstephen.Movie.Booking.Web.Application.jwt.JwtService;
import com.devstephen.Movie.Booking.Web.Application.repos.UserRepo;
import java.util.HashSet;
import java.util.Set;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

  private UserRepo userRepo;
  private PasswordEncoder passwordEncoder;
  private AuthenticationManager authenticationManager;
  private JwtService jwtService;

  public AuthenticationService(UserRepo userRepo, PasswordEncoder passwordEncoder,
      AuthenticationManager authenticationManager, JwtService jwtService) {
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
  }

  public User registerNormalUser(RegisterRequestDto registerRequestDto) {
    if (userRepo.findByUsername(registerRequestDto.getUsername()).isPresent()){
      throw new RuntimeException("User already registered");
    }

    Set<String> roles = new HashSet<>();
    roles.add("ROLE_USER");

    User user = new User();
    user.setUsername(registerRequestDto.getUsername());
    user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
    user.setEmail(registerRequestDto.getEmail());
    user.setRoles(roles);

    return userRepo.save(user);
  }

  public User registerAdmin(RegisterRequestDto registerRequestDto) {
    if (userRepo.findByUsername(registerRequestDto.getUsername()).isPresent()){
      throw new RuntimeException("User already registered");
    }

    Set<String> roles = new HashSet<>();
    roles.add("ROLE_USER");
    roles.add("ROLE_ADMIN");

    User user = new User();
    user.setUsername(registerRequestDto.getUsername());
    user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
    user.setEmail(registerRequestDto.getEmail());
    user.setRoles(roles);

    return userRepo.save(user);
  }

  public LoginResponseDto login(LoginRequestDto loginRequestDto){
    User user = userRepo.findByUsername(loginRequestDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found."));

    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            loginRequestDto.getUsername(),
            loginRequestDto.getPassword())
    );

    String token = jwtService.generateToken(user);
    return LoginResponseDto.builder()
                          .jwtToken(token)
                          .username(user.getUsername())
                          .roles(user.getRoles())
                          .build();
  }
}
