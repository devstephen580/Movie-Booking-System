package com.devstephen.Movie.Booking.Web.Application.controller;

import com.devstephen.Movie.Booking.Web.Application.dto.LoginRequestDto;
import com.devstephen.Movie.Booking.Web.Application.dto.LoginResponseDto;
import com.devstephen.Movie.Booking.Web.Application.dto.RegisterRequestDto;
import com.devstephen.Movie.Booking.Web.Application.entities.User;
import com.devstephen.Movie.Booking.Web.Application.servies.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

  private AuthenticationService authenticationService;

  public AdminController(AuthenticationService authenticationService) {
    this.authenticationService = authenticationService;
  }


  @PostMapping("/registeradmin")
  public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDto registerRequestDto){
    User user = authenticationService.registerAdmin(registerRequestDto);
    return ResponseEntity.ok(user);
  }

  @PostMapping("/loginadmin")
  public ResponseEntity<LoginResponseDto> loginAsAdmin(@RequestBody LoginRequestDto loginRequestDto){
    LoginResponseDto user = authenticationService.login(loginRequestDto);
    return ResponseEntity.ok(user);
  }
}
